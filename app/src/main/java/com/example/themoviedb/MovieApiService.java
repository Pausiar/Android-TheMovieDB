package com.example.themoviedb;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MovieApiService {

    @GET("discover/movie")
    Call<MovieResponse> getPopularMovies(
        @Query("api_key") String apiKey,
        @Query("region") String region
    );

    @GET("movie/upcoming")
    Call<MovieResponse> getUpcomingMovies(
        @Query("api_key") String apiKey,
        @Query("region") String region
    );
}
