package com.example.themoviedb;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieDBAPI {
    private MovieApiClient client;

    public MovieDBAPI() {
        client = new MovieApiClient();
    }

    public void getPopularMovies(String region, MovieCallback callback) {
        Call<MovieResponse> call = client.getApiService()
                .getPopularMovies(client.getApiKey(), region);

        call.enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Movie> movies = response.body().getResults();
                    callback.onSuccess(new ArrayList<>(movies));
                } else {
                    callback.onError("Error HTTP: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                callback.onError("Error de xarxa: " + t.getMessage());
                Log.e("MovieDBAPI", "Error", t);
            }
        });
    }

    public void getUpcomingMovies(String region, MovieCallback callback) {
        Call<MovieResponse> call = client.getApiService()
                .getUpcomingMovies(client.getApiKey(), region);

        call.enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Movie> movies = response.body().getResults();
                    callback.onSuccess(new ArrayList<>(movies));
                } else {
                    callback.onError("Error HTTP: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                callback.onError("Error de xarxa: " + t.getMessage());
                Log.e("MovieDBAPI", "Error", t);
            }
        });
    }

    // Interface per callbacks
    public interface MovieCallback {
        void onSuccess(ArrayList<Movie> movies);
        void onError(String error);
    }
}
