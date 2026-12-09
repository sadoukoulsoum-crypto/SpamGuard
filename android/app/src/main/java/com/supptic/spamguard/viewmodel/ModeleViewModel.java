package com.supptic.spamguard.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.supptic.spamguard.data.SpamRepository;
import com.supptic.spamguard.model.ModeleInfo;
import com.supptic.spamguard.model.Resultat;

public class ModeleViewModel extends ViewModel {

    private final SpamRepository repository;
    private final MutableLiveData<Resultat<ModeleInfo>> modele = new MutableLiveData<>();

    public ModeleViewModel() {
        this.repository = SpamRepository.getInstance();
    }

    public LiveData<Resultat<ModeleInfo>> getModele() {
        return modele;
    }

    /** Charge les métriques une seule fois, sauf si on force (bouton Réessayer). */
    public void charger(boolean forcer) {
        if (forcer || modele.getValue() == null) {
            repository.chargerModele(modele);
        }
    }
}
