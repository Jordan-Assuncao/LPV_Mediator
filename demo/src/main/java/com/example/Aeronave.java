package com.example;

public class Aeronave {

    public String solicitarPouso(String mensagem) {
        return TorreControle.getInstancia()
                .receberSolicitacaoPouso(mensagem);
    }

    public String solicitarDecolagem(String mensagem) {
        return TorreControle.getInstancia()
                .receberSolicitacaoDecolagem(mensagem);
    }

    public String solicitarEmergencia(String mensagem) {
        return TorreControle.getInstancia()
                .receberSolicitacaoEmergencia(mensagem);
    }
}