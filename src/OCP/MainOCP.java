package src.OCP;

public class MainOCP {

    public static void main(String[] args) {

        Pagamento pagamento1 = new PagamentoCartao();
        Pagamento pagamento2 = new PagamentoPix();
        Pagamento pagamento3 = new PagamentoDinheiro();

        pagamento1.pagar(100);
        pagamento2.pagar(50);
        pagamento3.pagar(25);
    }
}