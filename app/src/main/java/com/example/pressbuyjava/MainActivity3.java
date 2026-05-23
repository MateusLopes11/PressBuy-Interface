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

public class MainActivity3 extends AppCompatActivity {
    private Button butHome;
    private Button butPerfil;
    private Button butFavorito;
    private Button butConfig;
    private Button butEntrar;

    private EditText editNome;
    private EditText editEmail;

    private EditText editSenha;
    private EditText editaConfirSenha;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        butHome = findViewById(R.id.butonHome);
        butPerfil = findViewById(R.id.butPefil);
        butFavorito = findViewById(R.id.butFavorito);
        butConfig = findViewById(R.id.butConfigura);
        butEntrar = findViewById(R.id.butEntrar);

        editNome = findViewById(R.id.editNome);
        editEmail = findViewById(R.id.editEmail);
        editSenha = findViewById(R.id.editSenha);
        editaConfirSenha = findViewById(R.id.editConfirSenha);



        butHome.setOnClickListener(v -> irPara(MainActivity6.class));
        butPerfil.setOnClickListener(v -> irPara(MainActivity.class));
        butFavorito.setOnClickListener(v -> irPara(MainActivity5.class));
        butConfig.setOnClickListener(v -> irPara(MainActivity2.class));
        butEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = editNome.getText().toString();
                String email = editEmail.getText().toString();
                String senha = editSenha.getText().toString();
                String ConfiSenha = editaConfirSenha.getText().toString();

                if (nome.isEmpty()){
                    editNome.setError("Prencha o campo: Nome ");
                }
                else if (email.isEmpty()){
                    editEmail.setError("Preencha o campo: Email");
                }
                else if (senha.isEmpty()){
                    editEmail.setError("Preencha o campo: Senha");
                }
                else if (ConfiSenha.isEmpty()){
                    editEmail.setError("Preencha o campo: Confirmar Senha");
                }else {
                    Toast.makeText(MainActivity3.this, "Registro Efetuado", Toast.LENGTH_LONG).show();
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