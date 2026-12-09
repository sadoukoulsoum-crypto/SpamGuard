package com.supptic.spamguard.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.supptic.spamguard.data.SpamRepository;
import com.supptic.spamguard.model.AnalyseResponse;
import com.supptic.spamguard.model.Resultat;

public class AnalyseViewModel extends ViewModel {

    private static final int LONGUEUR_MAX = 1000;

    private final SpamRepository repository;
    private final MutableLiveData<Resultat<AnalyseResponse>> resultat = new MutableLiveData<>();

    public AnalyseViewModel() {
        this.repository = SpamRepository.getInstance();
    }

    public LiveData<Resultat<AnalyseResponse>> getResultat() {
        return resultat;
    }

    /** Valide le texte localement (même règle que l'API) puis lance l'analyse. */
    public void analyser(String texte) {
        String propre = texte == null ? "" : texte.trim();
        if (propre.isEmpty() || propre.length() > LONGUEUR_MAX) {
            resultat.setValue(Resultat.erreur(
                    "Le texte doit contenir entre 1 et " + LONGUEUR_MAX + " caractères."));
            return;
        }
        repository.analyser(propre, resultat);
    }
}
