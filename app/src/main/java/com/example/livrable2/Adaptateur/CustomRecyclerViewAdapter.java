package com.example.livrable2.Adaptateur;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.livrable2.Modele.Film;
import com.example.livrable2.R;
import com.example.livrable2.Vue.DetailFilmActivity;

import java.util.List;

public class CustomRecyclerViewAdapter extends RecyclerView.Adapter<FilmViewHolder> {

    private List<Film> films;
    private Context context;
    private LayoutInflater mLayoutInflater;

    public CustomRecyclerViewAdapter(List<Film> films, Context context) {
        this.films = films;
        this.context = context;
        this.mLayoutInflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public FilmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int
            viewType) {
        View recyclerViewItem =
                mLayoutInflater.inflate(R.layout.recycleview_item_layout, parent, false);
        recyclerViewItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleRecyclerItemClick( (RecyclerView)parent, v);
            }
        });
        return new FilmViewHolder(recyclerViewItem);
    }
    private void handleRecyclerItemClick(RecyclerView parent, View v) {
        int itemPosition = parent.getChildLayoutPosition(v);
        Film films = this.films.get(itemPosition);
       Intent i =new Intent(context, DetailFilmActivity.class);

       i.putExtra("id",films.getId());
       context.startActivity(i);
    }
    @Override
    public void onBindViewHolder(@NonNull FilmViewHolder holder, int position) {
        Film films = this.films.get(position);
        holder.tvTitre.setText(films.getTitle());

        RequestOptions requestOptions = new RequestOptions();
        requestOptions.placeholder(R.drawable.ic_launcher_background);
        requestOptions.error(R.drawable.ic_launcher_foreground);
        Glide.with(context)
                .load("https://image.tmdb.org/t/p/w500"+films.getPoster_path())
                .apply(requestOptions)
                .override(550, 550)
                .into(holder.ivFilm);
    }

    @Override
    public int getItemCount() {
        return films.size();
    }
}
