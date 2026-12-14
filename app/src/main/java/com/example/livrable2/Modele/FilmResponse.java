package com.example.livrable2.Modele;

import java.util.List;

public class FilmResponse {


    private int page;
    private List<Film> results;
    private int total_pages;
    private int total_results;

    public int getPage() {
        return page;
    }

    public List<Film> getResults() {
        return results;
    }

    public int getTotal_pages() {
        return total_pages;
    }

    public int getTotal_results() {
        return total_results;
    }
}
