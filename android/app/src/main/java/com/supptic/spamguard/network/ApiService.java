package com.supptic.spamguard.network;

import com.supptic.spamguard.model.AnalyseRequest;
import com.supptic.spamguard.model.AnalyseResponse;
import com.supptic.spamguard.model.ModeleInfo;

import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/** Interface Retrofit : une méthode par route du contrat d'API. */
public interface ApiService {

    @GET("api/sante")
    Call<Map<String, String>> sante();

    @GET("api/modele")
    Call<ModeleInfo> modele();

    @POST("api/analyser")
    Call<AnalyseResponse> analyser(@Body AnalyseRequest requete);
}
