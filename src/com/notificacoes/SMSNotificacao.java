package com.notificacoes;

/**
 * Concrete Product - implementação de notificação por SMS.
 */
public class SMSNotificacao implements Notificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("========================================");
        System.out.println("📱 SMS ENVIADO");
        System.out.println("Para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("========================================");
    }

    @Override
    public String getCanal() {
        return "SMS";
    }
}
