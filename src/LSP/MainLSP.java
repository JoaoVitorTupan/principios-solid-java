package src.LSP;

public class MainLSP {

    public static void main(String[] args) {

        Produto produto1 = new Pizza();
        Produto produto2 = new Hamburguer();
        Produto produto3 = new Bebida();

        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();
    }
}