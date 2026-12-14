package com.example.livrable2.API;

import com.example.livrable2.Modele.CategorieResponse;
import com.example.livrable2.Modele.DetailFilm;
import com.example.livrable2.Modele.Film;
import com.example.livrable2.Modele.FilmResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface TMDBAPI {
//liste des films populaire
    @GET("movie/popular")
    Call<FilmResponse> getFilmsPopulaire
            (@Query("api_key") String API_KEY,
              @Query("language") String language,
              @Query("page") int page
    );

//detail d'un film
    @GET("movie/{id}")
    Call<DetailFilm> getDetailFilm
            (@Path("id") int id,
             @Query("api_key") String API_KEY,
             @Query("language") String language

            );
    //recherche d'un film par mot clé
    @GET("search/movie")
    Call<FilmResponse> rechercherFilms
            (@Query("api_key") String API_KEY,
             @Query("language") String language,
             @Query("query") String query,
             @Query("page") int page
    );

    //liste des categorie

            @GET("genre/movie/list")
            Call<CategorieResponse> getCategories
            ( @Query("api_key") String API_KEY,
             @Query("language") String language

            );

        //liste des films par categorie
        @GET("discover/movie")
        Call<FilmResponse> getFilmsCategorie
        (@Query("api_key") String API_KEY,
         @Query("language") String language,
         @Query("with_genres") int id,
         @Query("page") int page
        );

}
