package com.supptic.spamguard.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.supptic.spamguard.data.AnalyseRepository;
import com.supptic.spamguard.data.Resultat;
import com.supptic.spamguard.model.InfosModele;

public class ModeleViewModel extends ViewModel {

    private final AnalyseRepository repository = AnalyseRepository.getInstance();
    private final MutableLiveData<Resultat<InfosModele>> modele = new MutableLiveData<>();

    public LiveData<Resultat<InfosModele>> getModele() {
        return modele;
    }

    /** Charge les métriques une seule fois, sauf si on force (bouton Réessayer). */
    public void charger(boolean forcer) {
        if (forcer || modele.getValue() == null) {
            repository.infosModele(modele::setValue);
        }
    }
}
