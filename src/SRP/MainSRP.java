public class MainSRP {

    public static void main(String[] args) {

        Pedido pedido = new Pedido(1, "João", 59.90);

        PedidoRepository repository = new PedidoRepository();
        PedidoRelatorio relatorio = new PedidoRelatorio();

        repository.salvar(pedido);
        relatorio.exibir(pedido);
    }
}