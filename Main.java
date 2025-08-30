public class Main {
    public static void main(String[] args) {
        // Criando clientes
        Observer cliente1 = new Cliente("João");
        Observer cliente2 = new Cliente("Maria");

        // Criando promoção
        Promocao promocao = new Promocao();
        promocao.adicionarObserver(cliente1);
        promocao.adicionarObserver(cliente2);

        // Disparando promoção
        promocao.novaPromocao("50% de desconto em todos os produtos!");
        
        // Remover um cliente e disparar nova promoção
        promocao.removerObserver(cliente1);
        promocao.novaPromocao("Frete grátis para compras acima de R$100!");
    }
}
