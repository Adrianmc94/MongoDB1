package org.example.model;
import java.util.List;

public class Pokemon {
    private String nome;
    private List<String> tipo;
    private int nivel;
    private List<String> habilidades;
    private Object idAdestrador; // Usamos Object porque pode ser String ou ObjectId

    // Constructor
    public Pokemon(String nome, List<String> tipo, int nivel, List<String> habilidades, Object idAdestrador) {
        this.nome = nome;
        this.tipo = tipo;
        this.nivel = nivel;
        this.habilidades = habilidades;
        this.idAdestrador = idAdestrador;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<String> getTipo() { return tipo; }
    public void setTipo(List<String> tipo) { this.tipo = tipo; }

    public int getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    public List<String> getHabilidades() { return habilidades; }
    public void setHabilidades(List<String> habilidades) { this.habilidades = habilidades; }

    public Object getIdAdestrador() { return idAdestrador; }
    public void setIdAdestrador(Object idAdestrador) { this.idAdestrador = idAdestrador; }
}
