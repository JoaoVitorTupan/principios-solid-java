package src.ISP;

public class MainISP {
    public static void main(String[] args) {

        Administrador admin = new Administrador();
        Entregador entregador = new Entregador();

        admin.enviarNotificacao();
        admin.gerarRelatorio();
        admin.gerenciarPedidos();

        entregador.gerenciarEntregas();
    }
}