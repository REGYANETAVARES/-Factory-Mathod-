package com.notificacoes;

/**
 * Código Cliente (Main) - Aplicação 1
 * Demonstra o uso do padrão Factory Method para envio de notificações.
 * O cliente não conhece as classes concretas de Notificacao,
 * apenas trabalha com NotificacaoCreator e a interface Notificacao.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  SISTEMA DE NOTIFICAÇÕES - Factory Method   ");
        System.out.println("==============================================\n");

        // O cliente trabalha com o tipo abstrato NotificacaoCreator
        // sem conhecer qual Notificacao concreta será criada

        NotificacaoCreator emailCreator = new EmailCreator();
        emailCreator.notificar("cliente@email.com", "Sua compra foi confirmada!");

        NotificacaoCreator smsCreator = new SMSCreator();
        smsCreator.notificar("+55 64 99999-0000", "Seu pedido saiu para entrega.");

        NotificacaoCreator pushCreator = new PushCreator();
        pushCreator.notificar("device-token-abc123", "Você tem uma nova mensagem!");

        System.out.println("==============================================");
        System.out.println("  Todas as notificações foram enviadas!");
        System.out.println("==============================================");
    }
}
