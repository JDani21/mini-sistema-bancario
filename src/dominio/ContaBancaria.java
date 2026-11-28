package dominio;

import java.util.Locale;

public class ContaBancaria {
    private static final Locale LOCALE_PT_BR = Locale.forLanguageTag("pt-BR");

    private String titular;
    private int numeroConta;
    private double saldo;

    public void setTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            System.out.println("Erro: o titular não pode ser nulo, vazio ou conter apenas espaços.");
            return;
        }
        this.titular = titular.trim();
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Erro: o número da conta deve ser maior que zero.");
            return;
        }
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return this.titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if (!isValorValido(valor)) {
            System.out.println("Erro: valor de depósito inválido. Informe um valor positivo e finito.");
            return;
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (!isValorValido(valor)) {
            System.out.println("Erro: valor de saque inválido. Informe um valor positivo e finito.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para realizar o saque.");
            return;
        }
        this.saldo -= valor;
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("Erro: a conta de destino não pode ser nula.");
            return;
        }
        if (destino == this) {
            System.out.println("Erro: a conta de destino deve ser diferente da conta de origem.");
            return;
        }
        if (!isValorValido(valor)) {
            System.out.println("Erro: valor de transferência inválido. Informe um valor positivo e finito.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para realizar a transferência.");
            return;
        }
        this.saldo -= valor;
        destino.saldo += valor;
    }

    public void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.println(String.format(LOCALE_PT_BR, "Saldo: R$ %.2f", this.saldo));
    }

    private boolean isValorValido(double valor) {
        return Double.isFinite(valor) && valor > 0;
    }
}
