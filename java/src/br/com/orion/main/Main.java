package br.com.orion.main;

import br.com.orion.entities.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== RELATÓRIO DO SISTEMA ORION =====");

        System.out.println("\n--- 1. CADASTROS ---");
        Guardiao guardiao1 = new Guardiao("Carlos Souza", "(11) 91111-1111",
                "Rua das Flores", 120, 1, "100200300", true);
        Guardiao guardiao2 = new Guardiao("Ana Lima", "(11) 92222-2222",
                "Rua das Flores", 98, 2, "100200301", true);
        Guardiao guardiao3 = new Guardiao("José Pereira", "(11) 93333-3333",
                "Rua do Córrego", 15, 3, "100200302", true);
        System.out.println(guardiao1);
        System.out.println(guardiao2);
        System.out.println(guardiao3);

        Morador morador1 = new Morador(1, "Dona Lurdes", "(11) 94444-4444",
                "Rua das Flores", 110, "ACAMADO", true, guardiao1, guardiao2);
        Morador morador2 = new Morador(2, "Seu Antônio", "(11) 95555-5555",
                "Rua do Córrego", 20, "CADEIRANTE", true, guardiao3, null);
        System.out.println(morador1);
        System.out.println(morador2);

        try {
            new Morador(3, "Teste Sem Consentimento", "(11) 96666-6666", "Rua A", 1,
                    "IDOSO_SOZINHO", false, guardiao1, null);
        } catch (IllegalArgumentException erro) {
            System.out.println("Cadastro recusado -> " + erro.getMessage());
        }

        Sentinela sentinela1 = new Sentinela(1, "Córrego do Jardim - Rua das Flores",
                300, 600, "ATIVA");
        List<Morador> moradoresDoCorrego = new ArrayList<>();
        moradoresDoCorrego.add(morador1);
        moradoresDoCorrego.add(morador2);
        sentinela1.setMoradores(moradoresDoCorrego);
        System.out.println(sentinela1);

        Abrigo abrigo1 = new Abrigo(1, "EMEF Jardim Esperança", "Av. Central", 500,
                120, "(11) 3333-0000");
        System.out.println(abrigo1);

        System.out.println("\n--- 2. F1: classificarNivel e registrarLeitura ---");
        System.out.println("classificarNivel(150) = " + sentinela1.classificarNivel(150));
        System.out.println("classificarNivel(450) = " + sentinela1.classificarNivel(450));
        System.out.println("classificarNivel(700) = " + sentinela1.classificarNivel(700));
        Leitura leitura1 = sentinela1.registrarLeitura(150);
        Leitura leitura2 = sentinela1.registrarLeitura(450);
        Leitura leitura3 = sentinela1.registrarLeitura(720);
        System.out.println(leitura1);
        System.out.println(leitura2);
        System.out.println(leitura3);

        System.out.println("\n--- 3. F2: dispararAlerta ---");
        Alerta semAlerta = sentinela1.dispararAlerta(leitura1);
        if (semAlerta == null) {
            System.out.println("Leitura NORMAL -> nenhum alerta criado");
        }
        Alerta alerta1 = sentinela1.dispararAlerta(leitura3);
        System.out.println("Leitura ALERTA -> " + alerta1);
        for (Confirmacao confirmacao : alerta1.getConfirmacoes()) {
            System.out.println("   " + confirmacao);
        }
        Leitura leitura4 = sentinela1.registrarLeitura(760);
        Alerta repetido = sentinela1.dispararAlerta(leitura4);
        if (repetido == null) {
            System.out.println("Nova leitura 760 -> nenhum alerta novo (RN04)");
        }

        System.out.println("\n--- 4. F4: listarPendentes (antes das retiradas) ---");
        for (Morador pendente : alerta1.listarPendentes()) {
            System.out.println("   Ainda em casa: " + pendente.getNome()
                    + " (" + pendente.getTipoNecessidade() + ")");
        }

        System.out.println("\n--- 5. F3: confirmarRetirada ---");
        boolean errado = alerta1.confirmarRetirada(guardiao3, morador1);
        System.out.println("José confirma Dona Lurdes (não é guardião) -> " + errado);
        boolean certo = alerta1.confirmarRetirada(guardiao1, morador1);
        System.out.println("Carlos confirma Dona Lurdes -> " + certo);

        System.out.println("\n--- 6. F4: listarPendentes (depois) ---");
        for (Morador pendente : alerta1.listarPendentes()) {
            System.out.println("   Ainda em casa: " + pendente.getNome()
                    + " (" + pendente.getTipoNecessidade() + ")");
        }
        boolean antonio = alerta1.confirmarRetirada(guardiao3, morador2);
        System.out.println("José confirma Seu Antônio -> " + antonio);
        System.out.println("Pendentes agora: " + alerta1.listarPendentes().size());

        System.out.println("\n--- 7. ESTADO FINAL ---");
        System.out.println(sentinela1);
        System.out.println(alerta1);
        for (Confirmacao confirmacao : alerta1.getConfirmacoes()) {
            System.out.println("   " + confirmacao);
        }
    }
}
