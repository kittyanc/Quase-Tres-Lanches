// representa os salgadinhos fritos ou assados
public class Salgadinho extends Prato {
    private String tipo; // frito ou assado
    private String massa;
    private String recheio;

    public Salgadinho(double preco, String validade, double peso, String tipo, String massa, String recheio) {
        super(preco, validade, peso);
        this.tipo = tipo;
        this.massa = massa;
        this.recheio = recheio;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMassa() {
        return massa;
    }

    public String getRecheio() {
        return recheio;
    }

    @Override
    public double calcularPreco() {
        // retorna o preco base do salgadinho
        return getPreco();
    }
}