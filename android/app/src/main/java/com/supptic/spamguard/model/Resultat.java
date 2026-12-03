package com.supptic.spamguard.model;

/**
 * Enveloppe des trois états d'un appel réseau : chargement / succès / erreur.
 * Les ViewModels exposent des LiveData<Resultat<T>> que les écrans observent.
 */
public class Resultat<T> {

    public enum Etat { CHARGEMENT, SUCCES, ERREUR }

    private final Etat etat;
    private final T donnees;
    private final String message;

    private Resultat(Etat etat, T donnees, String message) {
        this.etat = etat;
        this.donnees = donnees;
        this.message = message;
    }

    public static <T> Resultat<T> chargement() {
        return new Resultat<>(Etat.CHARGEMENT, null, null);
    }

    public static <T> Resultat<T> succes(T donnees) {
        return new Resultat<>(Etat.SUCCES, donnees, null);
    }

    public static <T> Resultat<T> erreur(String message) {
        return new Resultat<>(Etat.ERREUR, null, message);
    }

    public Etat getEtat() { return etat; }
    public T getDonnees() { return donnees; }
    public String getMessage() { return message; }
}
