package com.mycompany.streamingobserver;

public interface ISubject {
    void inscrever(IObserver observer, Genero genero);
    void cancelarInscricao(IObserver observer, Genero genero);
    void notificarInscritos(Conteudo conteudo);
}