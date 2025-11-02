package com.example.quote_app;

import android.os.Bundle;
import com.google.android.material.color.DynamicColors;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;



public class Home_Page extends AppCompatActivity {

    private ViewPager2 viewPager;
    private QuoteAdapter quoteAdapter;
    private List<Quote> quoteList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page);
        DynamicColors.applyToActivitiesIfAvailable(this.getApplication());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        viewPager = findViewById(R.id.viewPager);

        // Load quotes from JSON
        quoteList = loadQuotesFromJson();

        // Setup adapter
        quoteAdapter = new QuoteAdapter(quoteList);
        viewPager.setAdapter(quoteAdapter);

        // Setup page change listener for dots (we'll add this next)
        setupPageChangeListener();
    }
    private List<Quote> loadQuotesFromJson() {
        List<Quote> quotes = new ArrayList<>();
        try {
            InputStream is = getResources().openRawResource(R.raw.mock_data);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);

            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String quoteText = obj.getString("quote");
                String author = obj.getString("author");
                quotes.add(new Quote(quoteText, author));
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
        return quotes;
    }

    private void setupPageChangeListener() {
        // We'll implement this next for updating dots
    }
}