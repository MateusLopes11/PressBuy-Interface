package com.example.pressbuyjava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button butHome;
    private Button butPerfil;
    private Button butFavorito;
    private Button butConfig;

    private EditText editCampoNome;
    private EditText editCampoEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        butHome = findViewById(R.id.butonHome);
        butPerfil = findViewById(R.id.butPefil);
        butFavorito = findViewById(R.id.butFavorito);
        butConfig = findViewById(R.id.butConfigura);
        editCampoNome = findViewById(R.id.campoNome);
        editCampoEmail = findViewById(R.id.campoEmail);

        butHome.setOnClickListener(v -> irPara(MainActivity6.class));
        butPerfil.setOnClickListener(v -> irPara(MainActivity.class));
        butFavorito.setOnClickListener(v -> irPara(MainActivity5.class));
        butConfig.setOnClickListener(v -> irPara(MainActivity2.class));


        String nome  = "mateus";
        String email = "Lopes@gamil.com";

        editCampoNome.setText(nome);
        editCampoEmail.setText(email);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void irPara(Class<?> destino) {
        Intent intent = new Intent(this, destino);
        startActivity(intent);
        finish();
    }
}