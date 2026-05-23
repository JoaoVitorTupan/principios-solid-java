package src.DIP;

public class SMS implements CanalNotificacao {
    
    @Override
    public void enviar(String mensagem) {

        System.out.println("SMS enviado: " + mensagem);
    }
}