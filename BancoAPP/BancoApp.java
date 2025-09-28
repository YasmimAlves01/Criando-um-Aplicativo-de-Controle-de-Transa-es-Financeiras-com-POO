package BancoAPP;

public class BancoApp {
    public static void main(String[] args) {
        Conta conta1 = new ContaCorrente("Yasmim", "12345");
        Conta conta2 = new ContaCorrente("Lucas", "67890");

        Cliente cliente1 = new Cliente("Yasmim", conta1);
        Cliente cliente2 = new Cliente("Lucas", conta2);

        conta1.depositar(1000);
        conta1.transferir(conta2, 200);
        cliente1.realizarInvestimento("Tesouro Direto", 300);
        cliente1.exibirSaldo();
        cliente2.exibirSaldo();
    }
}