package com.example.pressbuyjava;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity4 extends AppCompatActivity {

    private Button butHome;
    private Button butPerfil;
    private Button butFavorito;
    private Button butConfig;
    private Button butCriar;
    private Button butEntrar;

    private EditText editEmail;
    private EditText editSenha;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);

        butHome = findViewById(R.id.butonHome);
        butPerfil = findViewById(R.id.butPefil);
        butFavorito = findViewById(R.id.butFavorito);
        butConfig = findViewById(R.id.butConfigura);
        butCriar = findViewById(R.id.butCriar);
        butEntrar = findViewById(R.id.butEntrar);

        editEmail = findViewById(R.id.editarEmail);
        editSenha = findViewById(R.id.editarSenha);

        butHome.setOnClickListener(v -> irPara(MainActivity6.class));
        butPerfil.setOnClickListener(v -> irPara(MainActivity.class));
        butFavorito.setOnClickListener(v -> irPara(MainActivity5.class));
        butConfig.setOnClickListener(v -> irPara(MainActivity2.class));
        butCriar.setOnClickListener(v -> irPara(MainActivity3.class));
        butEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int senhaCadastrada = 12345;
                String emailCadastrado = "Mateus";

                String senhaAtual = editSenha.getText().toString();
                String emailAtual = editEmail.getText().toString();

                if (senhaAtual.equals(String.valueOf(senhaCadastrada)) && emailCadastrado.equals(emailAtual)){
                    Toast.makeText(MainActivity4.this, "Login efetuado", Toast.LENGTH_LONG).show();
                    irPara(MainActivity.class);
                }
                else{
                    Toast.makeText(MainActivity4.this, "Email ou senha incorretos", Toast.LENGTH_LONG).show();
                }

            }
        });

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