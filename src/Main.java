public class Main {
    public static void main(String[] args) {
        Notificador email = new Notificador(new EmailNotificacao());
        email.notificar("Seu pedido foi confirmado!");

        Notificador sms = new Notificador(new SmsNotificacao());
        sms.notificar("Seu código de verificação é 7845832");

        Notificador push = new Notificador(new PushNotificacao());
        push.notificar("Você tem uma nova mensagem!");
    }
}