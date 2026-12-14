package com.example.livrable2.Adaptateur;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.livrable2.R;

public class FilmViewHolder extends RecyclerView.ViewHolder {

    TextView tvTitre;
    ImageView ivFilm;
    public FilmViewHolder(@NonNull View itemView) {
        super(itemView);

        tvTitre = itemView.findViewById(R.id.tvTitre);
        ivFilm = itemView.findViewById(R.id.ivFilm);
    }
}
