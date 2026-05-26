package com.example.zakatgold;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Set title
        getSupportActionBar().setTitle("About");

        // Enable back button (←)
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        TextView link = findViewById(R.id.link);

        link.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://github.com/yourrepo"));
            startActivity(intent);
        });
    }

    // Handle back button click
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // go back to MainActivity
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}