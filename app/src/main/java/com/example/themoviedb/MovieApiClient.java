package com.example.themoviedb;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MovieApiClient {
    private static final String BASE_URL = "https://api.themoviedb.org/3/";
    private static final String API_KEY = "23698db67d58c62f4d16a55c2d9d1b6d";

    private MovieApiService apiService;

    public MovieApiClient() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(MovieApiService.class);
    }

    public MovieApiService getApiService() {
        return apiService;
    }

    public String getApiKey() {
        return API_KEY;
    }
}
