package com.example.nutriinfo;

import java.util.List;

public class ApiResponse {
    public List<Hit> hits;
    public class Hit {
        public Recipe recipe;
    }

    public static class Recipe {
        public String label;
        public String image;
        public String source;
        public String url;
        public float calories;


        public Recipe(String pasta, String url, String cookingSource, String url1, float v) {
        }
    }
}

