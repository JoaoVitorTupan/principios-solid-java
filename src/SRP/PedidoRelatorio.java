public class PedidoRelatorio {

    public void exibir(Pedido pedido) {

        System.out.println("Número: " + pedido.getNumero());
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Valor: R$ " + pedido.getValor());
    }
}