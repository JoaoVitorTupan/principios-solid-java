package src.DIP;

public class MainDIP {
    
    public static void main(String[] args) {

        CanalNotificacao email = new Email();

        SistemaNotificacao sistema = new SistemaNotificacao(email);

        sistema.notificar("Seu pedido saiu para entrega!");
    }
}