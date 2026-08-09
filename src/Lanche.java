// representa os lanches
public class Lanche extends Prato {
    private String pao;
    private String recheio;
    private String molho;

    public Lanche(double preco, String validade, double peso, String pao, String recheio, String molho) {
        super(preco, validade, peso);
        this.pao = pao;
        this.recheio = recheio;
        this.molho = molho;
    }

    public String getPao() {
        return pao;
    }

    public String getRecheio() {
        return recheio;
    }

    public String getMolho() {
        return molho;
    }

    @Override
    public double calcularPreco() {
        // retorna o preco base do lanche
        return getPreco();
    }
}