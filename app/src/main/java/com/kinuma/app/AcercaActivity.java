package com.kinuma.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Activity que muestra información de la aplicación.
 */
public class AcercaActivity extends AppCompatActivity {

    Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_acerca);

        btnVolver = findViewById(R.id.btnVolver);

        btnVolver.setOnClickListener(v -> {

            Intent intent = new Intent(
                    AcercaActivity.this,
                    MainActivity.class);

            startActivity(intent);

            finish();

        });

    }
}