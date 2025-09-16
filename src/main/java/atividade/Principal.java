package atividade;

public class Principal{
    public static void main(String args[]){
        Notificacao not = new Notificacao("Boa noite");

        NotificacaoSMS sms = new NotificacaoSMS("Tchau");

        not.enviar();

        sms.enviar();

    }
}