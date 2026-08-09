// representa as pizzas do cardapio
public class Pizza extends Prato {
    private String molho;
    private String recheio;
    private String borda;

    public Pizza(double preco, String validade, double peso, String molho, String recheio, String borda) {
        super(preco, validade, peso);
        this.molho = molho;
        this.recheio = recheio;
        this.borda = borda;
    }

    public String getMolho() {
        return molho;
    }

    public String getRecheio() {
        return recheio;
    }

    public String getBorda() {
        return borda;
    }

    @Override
    public double calcularPreco() {
        // retorna o preco base da pizza
        return getPreco();
    }
}