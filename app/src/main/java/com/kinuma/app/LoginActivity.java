package com.kinuma.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de inicio de sesión de la aplicación Kinuma.
 */
public class LoginActivity extends AppCompatActivity {

    Button btnIngresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Botón de ingreso
        btnIngresar = findViewById(R.id.btnIngresar);

        // Abre el menú principal
        btnIngresar.setOnClickListener(v -> {

            Intent intent = new Intent(LoginActivity.this,
                    MainActivity.class);

            startActivity(intent);

        });

    }
}