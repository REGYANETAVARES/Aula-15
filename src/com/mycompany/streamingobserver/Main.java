package com.mycompany.streamingobserver;

public class Main {
    public static void main(String[] args) {

        PlataformaStreaming plataforma = new PlataformaStreaming("StreamFlix");

        
        Usuario ana    = new Usuario("Ana",    plataforma);
        Usuario bruno  = new Usuario("Bruno",  plataforma);
        Usuario carla  = new Usuario("Carla",  plataforma);
        Usuario diego  = new Usuario("Diego",  plataforma);
        Usuario elaine = new Usuario("Elaine", plataforma);

       
        System.out.println("=== Configurando inscrições ===");
        ana.inscreverGenero(Genero.ANIME);
        ana.inscreverGenero(Genero.FICCAO_CIENTIFICA);

        bruno.inscreverGenero(Genero.ACAO);
        bruno.inscreverGenero(Genero.TERROR);

        carla.inscreverGenero(Genero.COMEDIA);
        carla.inscreverGenero(Genero.ANIME);

        diego.inscreverGenero(Genero.ACAO);
        diego.inscreverGenero(Genero.FICCAO_CIENTIFICA);
        diego.inscreverGenero(Genero.COMEDIA);

        elaine.inscreverGenero(Genero.TERROR);

        System.out.println("\n=== Novos conteúdos chegando! ===");

        plataforma.adicionarConteudo(
            new Conteudo("Attack on Titan: Final Season", Genero.ANIME, "Série"));

        plataforma.adicionarConteudo(
            new Conteudo("John Wick 5", Genero.ACAO, "Filme"));

        plataforma.adicionarConteudo(
            new Conteudo("It: Capítulo 3", Genero.TERROR, "Filme"));

        plataforma.adicionarConteudo(
            new Conteudo("Interestelar 2", Genero.FICCAO_CIENTIFICA, "Filme"));

        plataforma.adicionarConteudo(
            new Conteudo("De Volta para o Futuro Remake", Genero.COMEDIA, "Filme"));

     
        System.out.println("\n=== Bruno cancela inscrição em Terror ===");
        bruno.cancelarGenero(Genero.TERROR);

        plataforma.adicionarConteudo(
            new Conteudo("Terrifier 3", Genero.TERROR, "Filme"));
    }
}