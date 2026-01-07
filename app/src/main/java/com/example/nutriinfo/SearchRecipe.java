
package com.example.nutriinfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
public class SearchRecipe extends AppCompatActivity {
    private RecyclerView recyclerView;
    private RecipeAdapter recipeAdapter;
    private List<ApiResponse.Recipe> recipeList;
    private static final String APP_ID = "c6158589";
    private static final String API_KEY = "fc052cf6049254c6f920cf533c400d62";
    private static final String BASE_URL = "https://api.edamam.com/";
   // private static final String MEAL_TYPE ="breakfast";
    private static final String CUSINE_TYPE ="indian";

     EditText  searchtxt;
     Button searchbtn;
     Spinner mealTypeSpinner;
    String selectedMealType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_searchrecipe);
        String query = "healthy";

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(" Search Recipe ");

        // Create Retrofit instance and make API call
        makeApiCall(query);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        searchtxt = findViewById(R.id.search_recipe);
        searchbtn = findViewById(R.id.serchbtn);
        mealTypeSpinner = findViewById(R.id.mealTypeSpinner);

        searchbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String query = searchtxt.getText().toString().trim();
                if (!query.isEmpty()) {
                    makeApiCall(query);  // Pass the entered text to the API call
                } else {
                    searchtxt.setError("Please enter a recipe");
                }

            }
        });
        String[] mealTypes = {"Breakfast", "Lunch", "Dinner", "Snack"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, mealTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        mealTypeSpinner.setAdapter(adapter);
        mealTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                 selectedMealType = mealTypes[position];
                makeApiCall(selectedMealType); // Pass the selected meal type to the API call
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Default behavior, you can handle if necessary
            }
        });



        // Create sample data
        recipeList = new ArrayList<>();
        recipeList.add(new ApiResponse.Recipe("Pasta", "https://example.com/pasta.jpg", "Cooking Source", "https://example.com", 500f));
        recipeList.add(new ApiResponse.Recipe("Pizza", "https://example.com/pizza.jpg", "Recipe Source", "https://example.com", 800f));

        // Set up the adapter
        recipeAdapter = new RecipeAdapter(this,recipeList);
        recyclerView.setAdapter(recipeAdapter);
    }

    // Method to make the API call
    public void makeApiCall(String query) {
        // Create Retrofit instance
        ApiService apiService = RetrofitClient.getClient(BASE_URL).create(ApiService.class);

        // Make the API call
        Call<ApiResponse> call = apiService.searchRecipes(query, APP_ID, API_KEY,selectedMealType,CUSINE_TYPE);
        call.enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    recipeList.clear(); // Clear the old list
                    for (ApiResponse.Hit hit : apiResponse.hits) {
                        recipeList.add(hit.recipe); // Add new data
                    }
                    recipeAdapter.notifyDataSetChanged(); // Notify adapter about the updated data
                } else {
                    Log.e("Error", "Failed to get response");
                }
            }


            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Log.e("AllContentTag", "API call failed", t);
            }
        });
    }
}


