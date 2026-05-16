public class Main {

    public static void main(String[] args) {

        // Criando o carrinho
        CarrinhoCompras carrinho = new CarrinhoCompras();

        // Adicionando itens
        carrinho.adicionarItemNoCarrinho("feijao");
        carrinho.adicionarItemNoCarrinho("pamonha");
        carrinho.adicionarItemNoCarrinho("doce");

        // Mostrando itens
        carrinho.mostrarItensDoCarrinho();

        // Quantidade de itens
        carrinho.mostrarQuantidadeItens();

        // Removendo item
        carrinho.removerItemDoCarrinho("feijao");

        // Mostrando novamente
        carrinho.mostrarItensDoCarrinho();

        // Quantidade atualizada
        carrinho.mostrarQuantidadeItens();
    }
}
