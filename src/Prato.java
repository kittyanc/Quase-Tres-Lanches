// classe abstrata base para todos os pratos do cardapio
public abstract class Prato {
    private double preco;
    private String validade;
    private double peso;

    public Prato(double preco, String validade, double peso) {
        this.preco = preco;
        this.validade = validade;
        this.peso = peso;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getValidade() {
        return validade;
    }

    public double getPeso() {
        return peso;
    }

    // metodo abstrato para cada tipo de prato calcular seu preco
    public abstract double calcularPreco();
}