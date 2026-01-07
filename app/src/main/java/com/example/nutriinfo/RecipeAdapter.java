package com.example.nutriinfo;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

import android.annotation.SuppressLint;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    private Context context;
    private List<ApiResponse.Recipe> recipeList;

    public RecipeAdapter(Context context, List<ApiResponse.Recipe> recipeList) {
        this.context = context;
        this.recipeList = recipeList;
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_recipe, parent, false);
        return new RecipeViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        ApiResponse.Recipe recipe = recipeList.get(position);
        holder.recipeLabel.setText(recipe.label);
        holder.recipeSource.setText(recipe.source);
        holder.recipeCalories.setText("Calories: " + recipe.calories);
        Picasso.get().load(recipe.image).into(holder.recipeImage);
        holder.itemView.setOnClickListener(v -> {
            String youtubeSearchUrl = "https://www.youtube.com/results?search_query=" + Uri.encode(recipe.label);
            Intent intent = new Intent(Intent.ACTION_VIEW,Uri.parse(youtubeSearchUrl));
            intent.setPackage("com.google.android.youtube"); // Opens directly in the YouTube app if installed
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {

                context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(youtubeSearchUrl)));
            }
    });}

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    // ViewHolder class to hold the views for each item
    public static class RecipeViewHolder extends RecyclerView.ViewHolder {

        ImageView recipeImage;
        TextView recipeLabel, recipeSource, recipeCalories;

        public RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            recipeImage = itemView.findViewById(R.id.recipeImage);
            recipeLabel = itemView.findViewById(R.id.recipeLabel);
            recipeSource = itemView.findViewById(R.id.recipeSource);
            recipeCalories = itemView.findViewById(R.id.recipeCalories);
        }
    }
}


