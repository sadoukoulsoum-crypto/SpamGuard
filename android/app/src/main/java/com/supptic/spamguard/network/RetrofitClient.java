package com.supptic.spamguard.network;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/** Construit une seule instance de Retrofit pour toute l'application. */
public final class RetrofitClient {

    /**
     * 10.0.2.2 = l'ordinateur hôte vu depuis l'émulateur Android.
     * Téléphone réel (même Wi-Fi) : remplacer par l'IP du PC, ex. "http://192.168.1.20:8000/".
     */
    private static final String BASE_URL = "https://spamguard.sikapal.org/";

    private static ApiService api;

    private RetrofitClient() { }

    public static synchronized ApiService getApi() {
        if (api == null) {
            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(10, TimeUnit.SECONDS)
                    .readTimeout(10, TimeUnit.SECONDS)
                    .build();

            api = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(ApiService.class);
        }
        return api;
    }
}
