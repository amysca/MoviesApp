package com.example.livrable2.Modele;

import java.util.List;

public class Film {
    private int id;
    private List<Integer> genre_ids;
    private String title;
    private String poster_path;

    public String getTitle() { return title;
    }

    public String getPoster_path() {
        return poster_path;
    }

    public List<Integer> getGenre_ids() {
        return genre_ids;
    }

    public int getId() {
        return id;
    }
}
