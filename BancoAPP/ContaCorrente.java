package BancoAPP;

public class ContaCorrente extends Conta {
    public ContaCorrente(String titular, String numero) {
        super(titular, numero);
    }

    @Override
    public void transferir(Conta destino, double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            destino.depositar(valor);
            registrarTransacao("Transferência PIX", valor);
        } else {
            System.out.println("Saldo insuficiente para transferência.");
        }
    }
}
