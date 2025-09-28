package BancoAPP;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private Conta conta;
    private List<Investimento> investimentos = new ArrayList<>();

    public Cliente(String nome, Conta conta) {
        this.nome = nome;
        this.conta = conta;
    }

    public void realizarInvestimento(String tipo, double valor) {
        if (valor <= conta.getSaldo()) {
            conta.sacar(valor);
            Investimento inv = new Investimento(tipo, valor);
            inv.aplicar();
            investimentos.add(inv);
        } else {
            System.out.println("Saldo insuficiente para investir.");
        }
    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: R$" + conta.getSaldo());
    }
}