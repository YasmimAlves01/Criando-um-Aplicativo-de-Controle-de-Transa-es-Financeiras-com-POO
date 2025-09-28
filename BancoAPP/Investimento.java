package BancoAPP;

public class Investimento {
    private String tipo;
    private double valor;

    public Investimento(String tipo, double valor) {
        this.tipo = tipo;
        this.valor = valor;
    }

    public void aplicar() {
        System.out.println("Investimento de R$" + valor + " aplicado em " + tipo);
    }
}