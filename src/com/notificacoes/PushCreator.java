package com.notificacoes;

/**
 * Concrete Creator - fábrica responsável por criar PushNotificacao.
 */
public class PushCreator extends NotificacaoCreator {

    @Override
    public Notificacao criarNotificacao() {
        return new PushNotificacao();
    }
}
