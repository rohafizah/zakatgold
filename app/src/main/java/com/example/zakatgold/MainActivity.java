package com.example.zakatgold;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText weight, value;
    Spinner typeSpinner;
    TextView result1, result2, result3;
    Button calcBtn, aboutBtn;

    double nisab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Title bar text
        getSupportActionBar().setTitle("Zakat Gold Calculator");

        weight = findViewById(R.id.weight);
        value = findViewById(R.id.value);
        typeSpinner = findViewById(R.id.typeSpinner);
        result1 = findViewById(R.id.result1);
        result2 = findViewById(R.id.result2);
        result3 = findViewById(R.id.result3);
        calcBtn = findViewById(R.id.calcBtn);
        aboutBtn = findViewById(R.id.aboutBtn);

        // Spinner
        String[] types = {"Keep", "Wear"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, types);
        typeSpinner.setAdapter(adapter);

        // About button
        aboutBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });

        // Calculate
        calcBtn.setOnClickListener(v -> {

            String wText = weight.getText().toString().trim();
            String vText = value.getText().toString().trim();

            if (wText.isEmpty() || vText.isEmpty()) {
                Toast.makeText(this, "⚠️ Please enter both weight and value", Toast.LENGTH_SHORT).show();
                return;
            }

            double w = Double.parseDouble(wText);
            double val = Double.parseDouble(vText);

            String type = typeSpinner.getSelectedItem().toString();

            nisab = type.equals("Keep") ? 85 : 200;

            double zakatWeight = w - nisab;

            if (zakatWeight <= 0) {
                result1.setText("Total Gold Value: RM 0.00");
                result2.setText("Zakat Payable: RM 0.00");
                result3.setText("Total Zakat: RM 0.00");
            } else {
                double payable = zakatWeight * val;
                double zakat = payable * 0.025;

                result1.setText(String.format("Total Gold Value: RM %.2f", (w * val)));
                result2.setText(String.format("Zakat Payable: RM %.2f", payable));
                result3.setText(String.format("Total Zakat (2.5%%): RM %.2f", zakat));
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.share) {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "Zakat Gold Calculator App");
            startActivity(Intent.createChooser(intent, "Share via"));
        }
        return super.onOptionsItemSelected(item);
    }
}