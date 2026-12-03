package com.supptic.spamguard.model;

/** Corps d'erreur renvoyé par l'API (422) : {"status": 422, "message": "..."} */
public class ErreurApi {
    private int status;
    private String message;

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
