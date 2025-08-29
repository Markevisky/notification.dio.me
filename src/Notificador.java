public class Notificador {
    private Notificacao sendNotificacao;

    public Notificador(Notificacao sendNotificacao) {
        this.sendNotificacao = sendNotificacao;
    }

    public void notificar(String mensagem) {
        sendNotificacao.enviar(mensagem);
    }
}