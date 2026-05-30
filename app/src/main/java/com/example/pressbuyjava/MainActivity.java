package com.example.pressbuyjava;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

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
    private ImageView fotoPerfil; // Nova variável para a foto
    private DBHelper dbHelper;    // Instância do banco de dados

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inicializando os componentes visuais do seu XML
        butHome = findViewById(R.id.butonHome);
        butPerfil = findViewById(R.id.butPefil);
        butFavorito = findViewById(R.id.butFavorito);
        butConfig = findViewById(R.id.butConfigura);
        editCampoNome = findViewById(R.id.campoNome);
        editCampoEmail = findViewById(R.id.campoEmail);
        fotoPerfil = findViewById(R.id.imageView4); // ID do seu XML correspondente à foto principal

        // Inicializa o banco de dados
        dbHelper = new DBHelper(this);

        // NAVEGAÇÃO DOS BOTÕES
        butHome.setOnClickListener(v -> irPara(MainActivity6.class));
        butPerfil.setOnClickListener(v -> irPara(MainActivity.class));
        butFavorito.setOnClickListener(v -> irPara(MainActivity5.class));
        butConfig.setOnClickListener(v -> irPara(MainActivity2.class));

        // RECUPERA O EMAIL QUE FOI PASSADO PELA TELA DE LOGIN
        Intent dadosRecebidos = getIntent();
        String emailLogado = dadosRecebidos.getStringExtra("EMAIL_LOGADO");

        // Se o usuário veio direto do login (o email não é nulo)
        if (emailLogado != null) {
            // Busca o nome real salvo no banco de dados para esse e-mail
            String nomeReal = dbHelper.buscarNomePorEmail(emailLogado);

            // Preenche os campos da tela com os dados reais do banco
            editCampoNome.setText(nomeReal);
            editCampoEmail.setText(emailLogado);
        } else {
            // Caso de teste padrão se você abrir a tela sem logar
            editCampoNome.setText("Usuário Teste");
            editCampoEmail.setText("teste@pressbuy.com");
        }

        // COLOCANDO A FOTO DE PERFIL
        // Como é um protótipo, você pode usar uma imagem do próprio Android (um ícone de usuário padrão)
        fotoPerfil.setImageResource(android.R.drawable.ic_menu_myplaces);

        // Dica: Se quiser uma foto personalizada, cole um arquivo de imagem (ex: 'avatar.png')
        // dentro da pasta res/drawable e altere a linha acima para:
        // fotoPerfil.setImageResource(R.drawable.avatar);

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