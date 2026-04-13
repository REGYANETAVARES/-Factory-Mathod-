package com.notificacoes;

/**
 * Concrete Creator - fábrica responsável por criar SMSNotificacao.
 */
public class SMSCreator extends NotificacaoCreator {

    @Override
    public Notificacao criarNotificacao() {
        return new SMSNotificacao();
    }
}
