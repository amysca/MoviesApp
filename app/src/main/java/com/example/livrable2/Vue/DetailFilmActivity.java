
package com.example.livrable2.Vue;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.livrable2.API.TMDBAPI;
import com.example.livrable2.Modele.DetailFilm;
import com.example.livrable2.R;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DetailFilmActivity extends AppCompatActivity {

    private TextView tvTitre;
    private TextView tvSynopsis;
    private ImageView ivFilm;
    private RatingBar rbNote;

    private String API_KEY = "3fcc0e2e9ba283b6c0f01dc8e5f1996d";

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvTitre = findViewById(R.id.tvTitre);
        tvSynopsis = findViewById(R.id.tvSynopsis);
        ivFilm = findViewById(R.id.ivFilm);
        rbNote = findViewById(R.id.rbNote);


        //Instancier retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.themoviedb.org/3/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        //Instancier l'interface
        TMDBAPI TMDBAPI = retrofit.create(TMDBAPI.class);

        //Récupérer les détails du film et l'identifiant du film
        int id = getIntent().getIntExtra("id", -1);
        Call<DetailFilm> call = TMDBAPI.getDetailFilm(id,API_KEY, "fr-FR");

        //Afficher les détails du film
        call.enqueue(new Callback<DetailFilm>() {
            @Override
            public void onResponse(Call<DetailFilm> call, Response<DetailFilm> response) {


                    DetailFilm film = response.body();

                    tvTitre.setText(film.getTitle());
                    tvSynopsis.setText(film.getOverview());
                    rbNote.setRating(film.getVote_average());

                    RequestOptions requestOptions = new RequestOptions();
                    requestOptions.placeholder(R.drawable.ic_launcher_background);
                    requestOptions.error(R.drawable.ic_launcher_foreground);

                    Glide.with(DetailFilmActivity.this)
                            .load("https://image.tmdb.org/t/p/w500" + film.getPoster_path())
                            .apply(requestOptions)
                            .into(ivFilm);

            }

            @Override
            public void onFailure(Call<DetailFilm> call, Throwable t) {

                Log.e("RETROFIT_ERROR", "Erreur réseau", t);
                Toast.makeText(DetailFilmActivity.this, t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
