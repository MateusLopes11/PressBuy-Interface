package com.example.pressbuyjava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {
    private Button butHome;
    private Button butPerfil;
    private Button butFavorito;
    private Button butConfig;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);

        // Vinculando os botões do XML
        butHome = findViewById(R.id.butonHome);
        butPerfil = findViewById(R.id.butPefil);
        butFavorito = findViewById(R.id.butFavorito);
        butConfig = findViewById(R.id.butConfigura);

        // Configurando as ações de clique para navegar entre as atividades
        butHome.setOnClickListener(v -> irPara(MainActivity6.class));
        butPerfil.setOnClickListener(v -> irPara(MainActivity.class));

        // Como o usuário já está na MainActivity5 (Favoritos), não precisamos reiniciar a tela
        butFavorito.setOnClickListener(v -> {
            // Opcional: Apenas recarregar dados ou não fazer nada.
        });

        butConfig.setOnClickListener(v -> irPara(MainActivity2.class));

        // Ajuste das barras do sistema (Status Bar e Navigation Bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Método auxiliar para navegação limpa
    private void irPara(Class<?> destino) {
        Intent intent = new Intent(this, destino);
        startActivity(intent);
        finish(); // Fecha a tela atual para não acumular na pilha de telas
    }
}