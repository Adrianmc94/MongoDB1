package org.example.model;

public class Adestrador {
    private String nome;
    private int idade;
    private String cidade;

    // Constructor
    public Adestrador(String nome, int idade, String cidade) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
    }

    // Getters e Setters (importantes para que outras clases lean os datos)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
}
