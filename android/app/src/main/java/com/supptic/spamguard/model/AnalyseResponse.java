package com.supptic.spamguard.model;

import com.google.gson.annotations.SerializedName;

/** Réponse de POST /api/analyser : {"spam": true, "label": "spam", "probabilite_spam": 0.9731} */
public class AnalyseResponse {
    private boolean spam;
    private String label;

    @SerializedName("probabilite_spam")
    private double probabiliteSpam;

    public boolean isSpam() {
        return spam;
    }

    public String getLabel() {
        return label;
    }

    public double getProbabiliteSpam() {
        return probabiliteSpam;
    }
}
