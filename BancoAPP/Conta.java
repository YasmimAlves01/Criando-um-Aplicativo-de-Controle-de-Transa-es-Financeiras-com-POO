package BancoAPP;

public abstract class Conta {
    protected String titular;
    protected String numero;
    protected double saldo;

    public Conta(String titular, String numero) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        saldo += valor;
        registrarTransacao("Depósito", valor);
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            registrarTransacao("Saque", valor);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public abstract void transferir(Conta destino, double valor);

    protected void registrarTransacao(String tipo, double valor) {
        System.out.println(tipo + " de R$" + valor + " realizado na conta " + numero);
    }

    public double getSaldo() {
        return saldo;
    }
}