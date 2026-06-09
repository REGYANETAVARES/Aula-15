package com.mycompany.streamingobserver;

public class Conteudo {
    private String titulo;
    private Genero genero;
    private String tipo; 

    public Conteudo(String titulo, Genero genero, String tipo) {
        this.titulo = titulo;
        this.genero = genero;
        this.tipo = tipo;
    }

    public String getTitulo()  { return titulo; }
    public Genero getGenero()  { return genero; }
    public String getTipo()    { return tipo; }

    @Override
    public String toString() {
        return tipo + ": \"" + titulo + "\" [" + genero.getNome() + "]";
    }
}