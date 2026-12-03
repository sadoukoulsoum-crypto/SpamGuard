package com.supptic.spamguard.model;

/** Une analyse effectuée, conservée en mémoire (utilisée par l'écran Historique de l'étudiant A). */
public class HistoriqueItem {
    private final String texte;
    private final boolean spam;
    private final double probabiliteSpam;
    private final long horodatage;

    public HistoriqueItem(String texte, boolean spam, double probabiliteSpam, long horodatage) {
        this.texte = texte;
        this.spam = spam;
        this.probabiliteSpam = probabiliteSpam;
        this.horodatage = horodatage;
    }

    public String getTexte() { return texte; }
    public boolean isSpam() { return spam; }
    public double getProbabiliteSpam() { return probabiliteSpam; }
    public long getHorodatage() { return horodatage; }
}
