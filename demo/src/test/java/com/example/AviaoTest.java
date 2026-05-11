package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AviaoTest {

    @Test
    void deveSolicitarPouso() {

        Aviao aviao = new Aviao();

        assertEquals(
                "Torre de Controle recebeu solicitação.\n" +
                "Resposta da pista:\n" +
                ">>Pouso autorizado: Airbus A320",

                aviao.solicitarPouso("Airbus A320")
        );
    }

    @Test
    void deveSolicitarDecolagem() {

        Aviao aviao = new Aviao();

        assertEquals(
                "Torre de Controle recebeu solicitação.\n" +
                "Resposta da pista:\n" +
                ">>Decolagem autorizada: Boeing 737",

                aviao.solicitarDecolagem("Boeing 737")
        );
    }

    @Test
    void deveSolicitarEmergencia() {

        Aviao aviao = new Aviao();

        assertEquals(
                "Torre de Controle recebeu emergência.\n" +
                "Resposta da equipe:\n" +
                ">>Emergência máxima acionada: Pane no motor",

                aviao.solicitarEmergencia("Pane no motor")
        );
    }
}