package com.notificacoes;

/**
 * Creator abstrato - define o Factory Method e lógica comum.
 * As subclasses concretas são responsáveis por instanciar o produto correto.
 */
public abstract class NotificacaoCreator {

    /**
     * Factory Method - deve ser implementado pelas subclasses concretas.
     * Cada subclasse decide qual tipo de Notificacao criar.
     */
    public abstract Notificacao criarNotificacao();

    /**
     * Método da classe Creator que usa o Factory Method internamente.
     * O código cliente chama este método sem saber qual objeto será criado.
     */
    public void notificar(String destinatario, String mensagem) {
        Notificacao notificacao = criarNotificacao();
        System.out.println("[Sistema] Iniciando envio via " + notificacao.getCanal() + "...");
        notificacao.enviar(destinatario, mensagem);
        System.out.println("[Sistema] Notificação via " + notificacao.getCanal() + " concluída.\n");
    }
}
