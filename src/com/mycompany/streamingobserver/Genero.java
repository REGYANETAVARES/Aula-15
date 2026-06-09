package com.mycompany.streamingobserver;

public enum Genero {
    ACAO, COMEDIA, TERROR, ANIME, FICCAO_CIENTIFICA;

    public String getNome() {
        return switch (this) {
            case ACAO -> "Ação";
            case COMEDIA -> "Comédia";
            case TERROR -> "Terror";
            case ANIME -> "Anime";
            case FICCAO_CIENTIFICA -> "Ficção Científica";
        };
    }
}