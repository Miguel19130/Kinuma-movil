package com.kinuma.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Menú principal de la aplicación Kinuma.
 */
public class MainActivity extends AppCompatActivity {

    Button btnRegistro;
    Button btnAcerca;
    Button btnCerrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnRegistro = findViewById(R.id.btnRegistro);
        btnAcerca = findViewById(R.id.btnAcerca);
        btnCerrar = findViewById(R.id.btnCerrar);

        // Abre la pantalla de registro
        btnRegistro.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this,
                    RegistroActivity.class);

            startActivity(intent);

        });

        // Abre la pantalla Acerca de
        btnAcerca.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this,
                    AcercaActivity.class);

            startActivity(intent);

        });

        // Regresa al Login
        btnCerrar.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this,
                    LoginActivity.class);

            startActivity(intent);

            finish();

        });

    }
}