package com.notificacoes;

/**
 * Interface Product - define o contrato para todos os tipos de notificação.
 * Todos os canais de notificação devem implementar esta interface.
 */
public interface Notificacao {
    void enviar(String destinatario, String mensagem);
    String getCanal();
}
