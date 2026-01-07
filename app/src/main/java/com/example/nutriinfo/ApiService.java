package com.example.nutriinfo;

import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.Call;

public interface ApiService {
    @GET("search")
    Call<ApiResponse> searchRecipes(
            @Query("q") String query,           // The search term (e.g., "chicken")
            @Query("app_id") String appId,      // Your App ID
            @Query("app_key") String appKey,    // Your API key
            @Query("mealType") String mealType,
            @Query("cuisineType") String cuisineType

    );
}
