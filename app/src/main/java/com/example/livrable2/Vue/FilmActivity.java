
package com.example.livrable2.Vue;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.livrable2.API.TMDBAPI;
import com.example.livrable2.Adaptateur.CustomRecyclerViewAdapter;
import com.example.livrable2.Modele.Categorie;
import com.example.livrable2.Modele.CategorieResponse;
import com.example.livrable2.Modele.Film;
import com.example.livrable2.Modele.FilmResponse;
import com.example.livrable2.R;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class FilmActivity extends AppCompatActivity {

    private RecyclerView recycleview;
    private String API_KEY = "3fcc0e2e9ba283b6c0f01dc8e5f1996d";

    //Pagination
    private Button first, previous, next, last;
    private int page = 1;
    private int totalPages = 1;

    //Catégories
    private Spinner spCategorie;
    private Button btnShow;
    private int idCategorie = 0;

    //Recherche
    private EditText etRecherche;
    private Button btnRecherche;
    private String motCle = "";

    private TMDBAPI TMDBAPI;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_film);

        recycleview = findViewById(R.id.recycleview);

        //Récupérer les boutons de pagination
        first = findViewById(R.id.btnFirst);
        previous = findViewById(R.id.btnPrevious);
        next = findViewById(R.id.btnNext);
        last = findViewById(R.id.btnLast);

        //Récupérer les éléments des catégories
        spCategorie = findViewById(R.id.spCategorie);
        btnShow = findViewById(R.id.btnShow);

        //Récupérer les éléments de recherche
        etRecherche = findViewById(R.id.etRecherche);
        btnRecherche = findViewById(R.id.btnRecherche);

        //Instancier Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.themoviedb.org/3/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        //Instancier l'interface
        TMDBAPI = retrofit.create(TMDBAPI.class);

        //Afficher les films populaires
        afficherFilms();

        //Récupérer la liste des catégories
        Call<CategorieResponse> call =
                TMDBAPI.getCategories(API_KEY, "fr-FR");

        //Afficher les catégories dans le Spinner
        call.enqueue(new Callback<CategorieResponse>() {
            @Override
            public void onResponse(Call<CategorieResponse> call, Response<CategorieResponse> response) {

                    List<Categorie> categories = response.body().getGenres();

                    //Remplir le Spinner
                    ArrayAdapter<Categorie> adapter = new ArrayAdapter<>(
                            FilmActivity.this,
                            R.layout.spinner_categorie,
                            categories
                    );
                adapter.setDropDownViewResource(R.layout.spinner_categorie);
                spCategorie.setAdapter(adapter);
                }


            @Override
            public void onFailure(Call<CategorieResponse> call, Throwable t) {

                Log.e("RETROFIT_ERROR", "Erreur réseau", t);

                Toast.makeText(FilmActivity.this, t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        //Programmer le bouton Afficher
        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Categorie choix = (Categorie) spCategorie.getSelectedItem();

                if (choix != null) {

                    idCategorie = choix.getId();

                    motCle = "";
                    etRecherche.setText("");

                    page = 1;
                    totalPages = 1;

                    afficherFilms();
                }
            }
        });

        //Programmer le bouton Rechercher
        btnRecherche.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                motCle = etRecherche.getText().toString().trim();

                idCategorie = 0;

                page = 1;
                totalPages = 1;

                afficherFilms();
            }
        });

        //Première page
        first.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                page = 1;
                afficherFilms();
            }
        });

        //Page précédente
        previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (page > 1) {
                    page--;
                    afficherFilms();

                } else {
                    Toast.makeText(FilmActivity.this,
                            "No Previous Image",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Page suivante
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (page < totalPages) {
                    page++;
                    afficherFilms();

                } else {
                    Toast.makeText(FilmActivity.this,
                            "No Next Image", Toast.LENGTH_SHORT).show();
                }
            }
        });

        //Dernière page
        last.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                page = totalPages;
                afficherFilms();
            }
        });
    }

    //Afficher les films
    private void afficherFilms() {

        Call<FilmResponse> call;

        //Films par mot clé
        if (!motCle.isEmpty()) {

            call = TMDBAPI.rechercherFilms(
                    API_KEY, "fr-FR", motCle, page);

            //Films par catégorie
        } else if (idCategorie != 0) {

            call = TMDBAPI.getFilmsCategorie(
                    API_KEY, "fr-FR", idCategorie, page);

            //Films populaires
        } else {

            call = TMDBAPI.getFilmsPopulaire(
                    API_KEY, "fr-FR", page);
        }

        //Afficher la liste des films
        call.enqueue(new Callback<FilmResponse>() {
            @Override
            public void onResponse(Call<FilmResponse> call,
                                   Response<FilmResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    //Récupérer le nombre total de pages
                    totalPages = Math.min(
                            response.body().getTotal_pages(), 500);

                    //Récupérer les films
                    List<Film> films = response.body().getResults();

                    recycleview.setAdapter(
                            new CustomRecyclerViewAdapter(
                                    films, FilmActivity.this));

                    GridLayoutManager gridLayoutManager =
                            new GridLayoutManager(FilmActivity.this, 3);

                    recycleview.setLayoutManager(gridLayoutManager);

                    recycleview.scrollToPosition(0);

                } else {
                    Toast.makeText(FilmActivity.this,
                            "Erreur de chargement des films",
                            Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<FilmResponse> call, Throwable t) {
                Log.e("RETROFIT_ERROR", "Erreur réseau", t);

                Toast.makeText(FilmActivity.this,
                        t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
