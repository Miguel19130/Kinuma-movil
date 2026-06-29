package com.kinuma.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Activity para registrar usuarios.
 */
public class RegistroActivity extends AppCompatActivity {

    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(v -> {

            Toast.makeText(
                    RegistroActivity.this,
                    "Usuario registrado correctamente",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    RegistroActivity.this,
                    MainActivity.class);

            startActivity(intent);

            finish();

        });

    }
}