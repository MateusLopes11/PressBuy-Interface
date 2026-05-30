package com.example.pressbuyjava;

public class Jogo {
    private String nome;
    private double preco;
    private String urlImagem; // O Python vai mandar a URL da foto

    public Jogo(String nome, double preco, String urlImagem) {
        this.nome = nome;
        this.preco = preco;
        this.urlImagem = urlImagem;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public String getUrlImagem() { return urlImagem; }
}
