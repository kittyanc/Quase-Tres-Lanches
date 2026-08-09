// classe de teste para validar o funcionamento do prog
public class Main {


    public static void main(String[] args) {

        
        // criando alguns itens aleatorio
        Pizza pizzaCalabresa = new Pizza(45.0, "12/08/2026", 800.0, "tomate", "calabresa e queijo", "catupiry");
        Lanche xBurguer = new Lanche(22.0, "10/08/2026", 350.0, "brioche", "hamburguer e queijo", "maionese verde");
        Salgadinho coxinha = new Salgadinho(7.0, "09/08/2026", 150.0, "frito", "massa de batata", "frango com catupiry");

        // criando um pedido para o cliente
        Pedido pedido1 = new Pedido("carlos eduardo", 5.0);

        // adicionando os itens ao pedido
        pedido1.adicionarItem(pizzaCalabresa);
        pedido1.adicionarItem(xBurguer);
        pedido1.adicionarItem(coxinha);

        // simulando o pagamento com R$ 100 em dinheiro e imprimindo a fatura
        pedido1.mostrarFatura(100.0);
    }
}