package ConhecendoLambda;

interface Notificacao {
    void enviar(String mensagem);
}

public class notificador {
    public static void main(String[] args) {

        Notificacao notificacaoEmail = mensagem -> System.out.println("Enviou email: " + mensagem);
        Notificacao notificacaoWpp = mensagem -> System.out.println("Enviou WhatsApp message: " + mensagem);
        Notificacao notificacaoSms = mensagem -> System.out.println("Enviou SMS: " + mensagem);

        notificacaoEmail.enviar("Seu código de segurança é 1234");
        notificacaoWpp.enviar("Sua compra foi aprovada");
        notificacaoSms.enviar("O seu plano vence amanhã");
    }



    }