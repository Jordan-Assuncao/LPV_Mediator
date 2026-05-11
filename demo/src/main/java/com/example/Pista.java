package com.example;

public class Pista implements Setor {

    private static Pista instancia = new Pista();

    private Pista() {}

    public static Pista getInstancia() {
        return instancia;
    }

    public String receberPouso(String mensagem) {
        return "Pouso autorizado: " + mensagem;
    }

    public String receberDecolagem(String mensagem) {
        return "Decolagem autorizada: " + mensagem;
    }

    public String receberEmergencia(String mensagem) {
        return "Emergência encaminhada para a pista: " + mensagem;
    }
}