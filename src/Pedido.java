import java.util.ArrayList;

// gerencia os itens pedidos pelo cliente e calcula o valor final
public class Pedido {
    private String nomeCliente;
    private double taxaServico;
    private ArrayList<Prato> itensConsumidos;

    public Pedido(String nomeCliente, double taxaServico) {
        this.nomeCliente = nomeCliente;
        this.taxaServico = taxaServico;
        this.itensConsumidos = new ArrayList<>();
    }

    public void adicionarItem(Prato prato) {
        itensConsumidos.add(prato);
    }

    // soma o valor de todos os pratos consumidos
    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (Prato p : itensConsumidos) {
            subtotal += p.calcularPreco();
        }
        return subtotal;
    }

    // calcula o valor final somando a taxa de servico
    public double calcularTotal() {
        return calcularSubtotal() + taxaServico;
    }

    // mostra a fatura e calcula o troco se receber dinheiro
    public void mostrarFatura(double valorPagoDinheiro) {
        double total = calcularTotal();
        double troco = valorPagoDinheiro - total;

        System.out.println("\n ------- NOTA FISCAL ------");
        System.out.println("cliente: " + nomeCliente);
       
        System.out.println("itens consumidos:");

        for (Prato p : itensConsumidos) {
            System.out.println("- " + p.getClass().getSimpleName() + " | peso: " + p.getPeso() + "g | R$ " + p.calcularPreco());
        }

        
        System.out.println("subtotal: R$ " + calcularSubtotal());
        System.out.println("taxa de servico: R$ " + taxaServico);
        System.out.println("total a pagar: R$ " + total);
        System.out.println("valor pago em dinheiro: R$ " + valorPagoDinheiro);
        
        if (troco >= 0) {
            System.out.println("troco: R$ " + troco);
        } else {
            System.out.println("valor insuficiente! falta: R$ " + Math.abs(troco));
        }
       
    }
}