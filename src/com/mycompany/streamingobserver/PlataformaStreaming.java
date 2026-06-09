package com.mycompany.streamingobserver;

import java.util.*;

public class PlataformaStreaming implements ISubject {

    private String nomePlataforma;
    
    private Map<Genero, List<IObserver>> inscritos;

    public PlataformaStreaming(String nomePlataforma) {
        this.nomePlataforma = nomePlataforma;
        this.inscritos = new HashMap<>();
        for (Genero g : Genero.values()) {
            inscritos.put(g, new ArrayList<>());
        }
    }

    @Override
    public void inscrever(IObserver observer, Genero genero) {
        inscritos.get(genero).add(observer);
    }

    @Override
    public void cancelarInscricao(IObserver observer, Genero genero) {
        inscritos.get(genero).remove(observer);
    }

    @Override
    public void notificarInscritos(Conteudo conteudo) {
        List<IObserver> lista = inscritos.get(conteudo.getGenero());
        System.out.println("\n [" + nomePlataforma + "] Novo conteúdo adicionado: " + conteudo);
        if (lista.isEmpty()) {
            System.out.println("    Nenhum usuário inscrito neste gênero.");
        } else {
            System.out.println("   Notificando " + lista.size() + " usuário(s)...");
            for (IObserver o : lista) {
                o.notificar(conteudo);
            }
        }
    }

    public void adicionarConteudo(Conteudo conteudo) {
        notificarInscritos(conteudo);
    }
}