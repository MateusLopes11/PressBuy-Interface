package com.example.pressbuyjava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class MainActivity7 extends AppCompatActivity {
    private Button butHome;
    private Button butPerfil;
    private Button butFavorito;
    private Button butConfig;

    // Componentes dos Detalhes
    private TextView txtTitulo;
    private TextView txtPrecoBase;
    private ImageView imgJogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main7); // Primeiro inflamos o Layout

        // Agora inicializamos os componentes visuais
        butHome = findViewById(R.id.butonHome);
        butPerfil = findViewById(R.id.butPefil);
        butFavorito = findViewById(R.id.butFavorito);
        butConfig = findViewById(R.id.butConfigura);

        txtTitulo = findViewById(R.id.txtTituloDetalhe);
        txtPrecoBase = findViewById(R.id.txtPrecoPlataforma1);
        imgJogo = findViewById(R.id.imgDetalheJogo);

        // Ações dos botões do menu inferior/superior
        butHome.setOnClickListener(v -> irPara(MainActivity6.class));
        butPerfil.setOnClickListener(v -> irPara(MainActivity.class));
        butFavorito.setOnClickListener(v -> irPara(MainActivity5.class));
        butConfig.setOnClickListener(v -> irPara(MainActivity2.class));

        // CAPTURA OS DADOS VINDOS DO CLIQUE NO CARD
        Intent intent = getIntent();
        if (intent.hasExtra("NOME_JOGO")) {
            String nomeJogo = intent.getStringExtra("NOME_JOGO");
            double precoJogo = intent.getDoubleExtra("PRECO_JOGO", 0.0);
            String urlImagem = intent.getStringExtra("URL_IMAGEM");

            // Aplica os dados dinâmicos na tela
            txtTitulo.setText(nomeJogo);
            txtPrecoBase.setText(String.format("Preço Base: R$ %.2f", precoJogo));

            // Carrega a foto correta do jogo usando Glide
            Glide.with(this)
                    .load(urlImagem)
                    .placeholder(android.R.drawable.ic_menu_gallery) // Imagem temporária enquanto carrega
                    .into(imgJogo);
        }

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