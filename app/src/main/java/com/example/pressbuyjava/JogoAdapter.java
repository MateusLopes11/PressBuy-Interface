package com.example.pressbuyjava;

import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide; // Exemplo usando a biblioteca Glide
import java.util.List;



import java.util.List;
public class JogoAdapter extends RecyclerView.Adapter<JogoAdapter.JogoViewHolder> {

    private List<Jogo> listaJogos;


    public JogoAdapter(List<Jogo> listaJogos) {
        this.listaJogos = listaJogos;
    }

    @NonNull
    @Override
    public JogoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_jogo, parent, false);
        return new JogoViewHolder(view);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onBindViewHolder(@NonNull JogoViewHolder holder, int position) {
        Jogo jogo = listaJogos.get(position);
        holder.txtNome.setText(jogo.getNome());
        holder.txtPreco.setText(String.format("R$ %.2f", jogo.getPreco()));

        Glide.with(holder.itemView.getContext())
                .load(jogo.getUrlImagem())
                .into(holder.imgJogo);

        // ADICIONE ESTE BLOCO: Quando clicar no card, abre a tela de detalhes (MainActivity7)
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), MainActivity7.class);
            // Passa os dados do jogo atual para a próxima atividade
            intent.putExtra("NOME_JOGO", jogo.getNome());
            intent.putExtra("PRECO_JOGO", jogo.getPreco());
            intent.putExtra("URL_IMAGEM", jogo.getUrlImagem());
            holder.itemView.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaJogos.size();
    }

    public static class JogoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgJogo;
        TextView txtNome, txtPreco;

        public JogoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgJogo = itemView.findViewById(R.id.imgJogo);
            txtNome = itemView.findViewById(R.id.txtNomeJogo);
            txtPreco = itemView.findViewById(R.id.txtPrecoJogo);
        }
    }
}
