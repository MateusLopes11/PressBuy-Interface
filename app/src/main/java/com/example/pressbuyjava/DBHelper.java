package com.example.pressbuyjava;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "LojadeJogos.db";
    // Deixamos na versão 2 para que o Android force a atualização e crie a tabela de usuários
    private static final int DATABASE_VERSION = 2;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 1. Tabela de jogos (já existente)
        String criarTabelaJogos = "CREATE TABLE jogos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT, " +
                "preco REAL, " +
                "url_imagem TEXT)";
        db.execSQL(criarTabelaJogos);

        // 2. NOVA TABELA: Tabela de Usuários
        String criarTabelaUsuarios = "CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT, " +
                "email TEXT UNIQUE, " +
                "senha TEXT)";
        db.execSQL(criarTabelaUsuarios);

        // 3. Insere os seus jogos iniciais de teste (já existente)
        inserirJogoInicial(db, "Gears of War", 149.90, "https://upload.wikimedia.org/wikipedia/pt/6/62/Gears_of_war_capa.jpg");
        inserirJogoInicial(db, "Halo Infinite", 249.00, "https://upload.wikimedia.org/wikipedia/pt/b/b3/Halo_Infinite_capa.png");
        inserirJogoInicial(db, "Forza Horizon 5", 199.90, "https://upload.wikimedia.org/wikipedia/pt/e/eb/Forza_Horizon_5_capa.jpg");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Se o banco atualizar, ele apaga as tabelas antigas e chama o onCreate de novo
        db.execSQL("DROP TABLE IF EXISTS jogos");
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db);
    }

    // Método auxiliar para inserir os jogos de teste (já existente)
    private void inserirJogoInicial(SQLiteDatabase db, String nome, double preco, String url) {
        ContentValues values = new ContentValues();
        values.put("nome", nome);
        values.put("preco", preco);
        values.put("url_imagem", url);
        db.insert("jogos", null, values);
    }

    // Método para buscar os jogos e mandar para o RecyclerView (já existente)
    public List<Jogo> buscarTodosOsJogos() {
        List<Jogo> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT nome, preco, url_imagem FROM jogos", null);

        if (cursor.moveToFirst()) {
            do {
                String nome = cursor.getString(0);
                double preco = cursor.getDouble(1);
                String url = cursor.getString(2);
                lista.add(new Jogo(nome, preco, url));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    // ================= NOVOS MÉTODOS DE AUTENTICAÇÃO =================

    // Método para Salvar o Usuário no Banco (Usado na MainActivity3)
    public boolean cadastrarUsuario(String nome, String email, String senha) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nome", nome);
        values.put("email", email);
        values.put("senha", senha);

        long resultado = db.insert("usuarios", null, values);
        db.close();

        // Se o resultado for -1, significa que deu erro (ex: e-mail repetido)
        return resultado != -1;
    }

    // Método para verificar se o Login é válido (Usado na MainActivity4)
    public boolean verificarLogin(String email, String senha) {
        SQLiteDatabase db = this.getReadableDatabase();

        // Procura por uma linha onde o email E a senha coincidem
        String query = "SELECT * FROM usuarios WHERE email = ? AND senha = ?";
        Cursor cursor = db.rawQuery(query, new String[]{email, senha});

        int totalLinhas = cursor.getCount();
        cursor.close();
        db.close();

        // Retorna true se achou o usuário no banco
        return totalLinhas > 0;
    }
    // Adicione este método para pegar o nome através do e-mail
    public String buscarNomePorEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String nome = "";

        String query = "SELECT nome FROM usuarios WHERE email = ?";
        Cursor cursor = db.rawQuery(query, new String[]{email});

        if (cursor.moveToFirst()) {
            nome = cursor.getString(0); // Pega o valor da coluna 'nome'
        }

        cursor.close();
        db.close();
        return nome;
    }
}
