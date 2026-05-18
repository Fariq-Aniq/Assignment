package com.example.assignment; // Match your project package

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etGoldValue;
    private RadioGroup rgGoldType;
    private RadioButton rbKeep;
    private TextView tvTotalValue, tvZakatPayable, tvTotalZakat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind layout views
        etWeight = findViewById(R.id.etWeight);
        etGoldValue = findViewById(R.id.etGoldValue);
        rgGoldType = findViewById(R.id.rgGoldType);
        rbKeep = findViewById(R.id.rbKeep);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvZakatPayable = findViewById(R.id.tvZakatPayable);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });
    }

    private void calculateZakat() {
        // Design Practice: Form Input Validation
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etGoldValue.getText().toString().trim();

        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter the gold weight");
            return;
        }
        if (valueStr.isEmpty()) {
            etGoldValue.setError("Please enter the current gold value");
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double valuePerGram = Double.parseDouble(valueStr);

            // Establish uruf threshold (X) based on selected type
            double uruf = rbKeep.isChecked() ? 85.0 : 200.0;

            // Calculations
            double totalValue = weight * valuePerGram;
            double urufWeightDiff = weight - uruf;

            double zakatPayableValue = 0.0;
            if (urufWeightDiff > 0) {
                zakatPayableValue = urufWeightDiff * valuePerGram;
            }

            double totalZakat = zakatPayableValue * 0.025;

            // Display formatted outputs
            tvTotalValue.setText(String.format("Total Gold Value: RM %.2f", totalValue));
            tvZakatPayable.setText(String.format("Zakat Payable Value: RM %.2f", zakatPayableValue));
            tvTotalZakat.setText(String.format("Total Zakat: RM %.2f", totalZakat));

            // Helpful UX status feedback notice
            if (zakatPayableValue == 0) {
                Toast.makeText(this, "Weight is below uruf threshold. No zakat required.", Toast.LENGTH_LONG).show();
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid numeric input context", Toast.LENGTH_SHORT).show();
        }
    }

    // Set up ActionBar Menu Options
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            // Sharing functionality via standard Explicit Intent context
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            String shareMessage = "Check out my Gold Zakat Calculator App: " + getString(R.string.github_url);
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            startActivity(Intent.createChooser(shareIntent, "Share App Link Via"));
            return true;
        } else if (id == R.id.action_about) {
            // Navigate explicitly to your About Page layout activity
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}