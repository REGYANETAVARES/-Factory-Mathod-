package com.notificacoes;

/**
 * Concrete Creator - fábrica responsável por criar EmailNotificacao.
 */
public class EmailCreator extends NotificacaoCreator {

    @Override
    public Notificacao criarNotificacao() {
        return new EmailNotificacao();
    }
}
