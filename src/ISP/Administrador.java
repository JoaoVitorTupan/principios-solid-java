package src.ISP;

public class Administrador implements Notificacao, Relatorio, GerenciarPedidos {
    
    @Override
    public void enviarNotificacao() {

        System.out.println("Notificação enviada!");
    }

    @Override
    public void gerarRelatorio() {

        System.out.println("Relatório gerado!");
    }

    @Override
    public void gerenciarPedidos() {

        System.out.println("Pedidos gerenciados!");
    }
}