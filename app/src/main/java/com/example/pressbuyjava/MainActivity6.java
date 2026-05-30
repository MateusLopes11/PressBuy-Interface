package com.example.pressbuyjava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity6 extends AppCompatActivity {
    private RecyclerView recyclerView;
    private JogoAdapter adapter;
    private DBHelper dbHelper;
    private Button butHome;
    private Button butPerfil;
    private Button butFavorito;
    private Button butConfig;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);

        butHome = findViewById(R.id.butonHome);
        butPerfil = findViewById(R.id.butPefil);
        butFavorito = findViewById(R.id.butFavorito);
        butConfig = findViewById(R.id.butConfigura);

        butHome.setOnClickListener(v -> irPara(MainActivity6.class));
        butPerfil.setOnClickListener(v -> irPara(MainActivity4.class));
        butFavorito.setOnClickListener(v -> irPara(MainActivity5.class));
        butConfig.setOnClickListener(v -> irPara(MainActivity2.class));
        RecyclerView recyclerView = findViewById(R.id.recyclerViewJogos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        // 1. Inicializa o RecyclerView que colocamos no passo anterior
        recyclerView = findViewById(R.id.recyclerViewJogos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 2. Inicializa o Banco de Dados
        dbHelper = new DBHelper(this);

        // 3. Busca a lista de jogos salva no banco local do celular
        List<Jogo> listaDeJogos = dbHelper.buscarTodosOsJogos();

        // 4. Cola os dados no Adapter para preencher os Cards
        adapter = new JogoAdapter(listaDeJogos);
        recyclerView.setAdapter(adapter);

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