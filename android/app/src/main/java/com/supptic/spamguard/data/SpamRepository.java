package com.supptic.spamguard.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.supptic.spamguard.model.AnalyseRequest;
import com.supptic.spamguard.model.AnalyseResponse;
import com.supptic.spamguard.model.ErreurApi;
import com.supptic.spamguard.model.HistoriqueItem;
import com.supptic.spamguard.model.ModeleInfo;
import com.supptic.spamguard.model.Resultat;
import com.supptic.spamguard.network.ApiService;
import com.supptic.spamguard.network.RetrofitClient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Seul point d'accès aux données : appels réseau + historique en mémoire.
 * Les callbacks Retrofit s'exécutent sur le thread principal : setValue() est sûr.
 */
public class SpamRepository {

    private static SpamRepository instance;

    private final ApiService api;
    private final MutableLiveData<List<HistoriqueItem>> historique =
            new MutableLiveData<>(new ArrayList<>());

    private SpamRepository() {
        api = RetrofitClient.getApi();
    }

    public static synchronized SpamRepository getInstance() {
        if (instance == null) {
            instance = new SpamRepository();
        }
        return instance;
    }

    // ------------------------------------------------------------------
    // Historique (en mémoire, le plus récent en premier)
    // ------------------------------------------------------------------
    public LiveData<List<HistoriqueItem>> getHistorique() {
        return historique;
    }

    public void viderHistorique() {
        historique.setValue(new ArrayList<>());
    }

    private void ajouterHistorique(String texte, AnalyseResponse r) {
        List<HistoriqueItem> liste = new ArrayList<>();
        List<HistoriqueItem> actuelle = historique.getValue();
        liste.add(new HistoriqueItem(texte, r.isSpam(), r.getProbabiliteSpam(),
                System.currentTimeMillis()));
        if (actuelle != null) {
            liste.addAll(actuelle);
        }
        historique.setValue(liste);
    }

    // ------------------------------------------------------------------
    // POST /api/analyser
    // ------------------------------------------------------------------
    public void analyser(final String texte, final MutableLiveData<Resultat<AnalyseResponse>> cible) {
        cible.setValue(Resultat.chargement());
        api.analyser(new AnalyseRequest(texte)).enqueue(new Callback<AnalyseResponse>() {
            @Override
            public void onResponse(Call<AnalyseResponse> call, Response<AnalyseResponse> reponse) {
                if (reponse.isSuccessful() && reponse.body() != null) {
                    ajouterHistorique(texte, reponse.body());
                    cible.setValue(Resultat.succes(reponse.body()));
                } else {
                    cible.setValue(Resultat.erreur(messageHttp(reponse)));
                }
            }

            @Override
            public void onFailure(Call<AnalyseResponse> call, Throwable t) {
                cible.setValue(Resultat.erreur(messageReseau(t)));
            }
        });
    }

    // ------------------------------------------------------------------
    // GET /api/modele
    // ------------------------------------------------------------------
    public void chargerModele(final MutableLiveData<Resultat<ModeleInfo>> cible) {
        cible.setValue(Resultat.chargement());
        api.modele().enqueue(new Callback<ModeleInfo>() {
            @Override
            public void onResponse(Call<ModeleInfo> call, Response<ModeleInfo> reponse) {
                if (reponse.isSuccessful() && reponse.body() != null) {
                    cible.setValue(Resultat.succes(reponse.body()));
                } else {
                    cible.setValue(Resultat.erreur(messageHttp(reponse)));
                }
            }

            @Override
            public void onFailure(Call<ModeleInfo> call, Throwable t) {
                cible.setValue(Resultat.erreur(messageReseau(t)));
            }
        });
    }

    // ------------------------------------------------------------------
    // Messages d'erreur lisibles
    // ------------------------------------------------------------------
    private String messageHttp(Response<?> reponse) {
        if (reponse.errorBody() != null) {
            try {
                ErreurApi erreur = new Gson().fromJson(reponse.errorBody().string(), ErreurApi.class);
                if (erreur != null && erreur.getMessage() != null) {
                    return erreur.getMessage();
                }
            } catch (IOException | JsonSyntaxException ignore) {
                // corps illisible : on retombe sur le message générique
            }
        }
        return "Erreur du serveur (code " + reponse.code() + ").";
    }

    private String messageReseau(Throwable t) {
        return "Impossible de joindre le serveur. Vérifiez que l'API tourne (uvicorn) "
                + "et que l'adresse est correcte.";
    }
}
