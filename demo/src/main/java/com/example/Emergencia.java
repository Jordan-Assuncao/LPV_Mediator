package com.example;

public class Emergencia implements Setor {

    private static Emergencia instancia = new Emergencia();

    private Emergencia() {}

    public static Emergencia getInstancia() {
        return instancia;
    }

    public String receberPouso(String mensagem) {
        return "Equipe de emergência acompanhando pouso: " + mensagem;
    }

    public String receberDecolagem(String mensagem) {
        return "Equipe de emergência em prontidão: " + mensagem;
    }

    public String receberEmergencia(String mensagem) {
        return "Emergência máxima acionada: " + mensagem;
    }
}