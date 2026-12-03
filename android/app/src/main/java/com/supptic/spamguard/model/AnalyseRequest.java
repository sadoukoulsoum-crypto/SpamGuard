package com.supptic.spamguard.model;

/** Corps envoyé à POST /api/analyser : {"texte": "..."} */
public class AnalyseRequest {
    private final String texte;

    public AnalyseRequest(String texte) {
        this.texte = texte;
    }

    public String getTexte() {
        return texte;
    }
}
