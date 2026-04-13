package com.notificacoes;

/**
 * Concrete Product - implementação de notificação por Push Notification.
 */
public class PushNotificacao implements Notificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("========================================");
        System.out.println("🔔 PUSH NOTIFICATION ENVIADA");
        System.out.println("Dispositivo: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("========================================");
    }

    @Override
    public String getCanal() {
        return "Push Notification";
    }
}
