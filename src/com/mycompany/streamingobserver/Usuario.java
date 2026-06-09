package com.mycompany.streamingobserver;

import java.util.*;

public class Usuario implements IObserver {

    private String nome;
    private Set<Genero> generosInscritos;
    private PlataformaStreaming plataforma;

    public Usuario(String nome, PlataformaStreaming plataforma) {
        this.nome = nome;
        this.plataforma = plataforma;
        this.generosInscritos = new HashSet<>();
    }

    public void inscreverGenero(Genero genero) {
        generosInscritos.add(genero);
        plataforma.inscrever(this, genero);
        System.out.println("   " + nome + " inscrito em: " + genero.getNome());
    }

    public void cancelarGenero(Genero genero) {
        generosInscritos.remove(genero);
        plataforma.cancelarInscricao(this, genero);
        System.out.println("    " + nome + " cancelou inscrição em: " + genero.getNome());
    }

    @Override
    public void notificar(Conteudo conteudo) {
        System.out.println("    " + nome + " recebeu: " + conteudo);
    }

    public String getNome() { return nome; }
}