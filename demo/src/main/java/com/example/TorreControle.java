package com.example;

public class TorreControle {

    private static TorreControle instancia =
            new TorreControle();

    private TorreControle() {}

    public static TorreControle getInstancia() {
        return instancia;
    }

    public String receberSolicitacaoPouso(String mensagem) {

        return "Torre de Controle recebeu solicitação.\n" +
                "Resposta da pista:\n" +
                ">>" + Pista.getInstancia()
                .receberPouso(mensagem);
    }

    public String receberSolicitacaoDecolagem(String mensagem) {

        return "Torre de Controle recebeu solicitação.\n" +
                "Resposta da pista:\n" +
                ">>" + Pista.getInstancia()
                .receberDecolagem(mensagem);
    }

    public String receberSolicitacaoEmergencia(String mensagem) {

        return "Torre de Controle recebeu emergência.\n" +
                "Resposta da equipe:\n" +
                ">>" + Emergencia.getInstancia()
                .receberEmergencia(mensagem);
    }
}