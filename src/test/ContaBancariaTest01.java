package test;

import dominio.ContaBancaria;
import java.util.Locale;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        ContaBancaria conta01 = new ContaBancaria();
        ContaBancaria conta02 = new ContaBancaria();

        conta01.setTitular("Gustavo");
        conta01.setNumeroConta(1001);

        conta02.setTitular("Julia");
        conta02.setNumeroConta(1002);

        conta01.depositar(1000.00);
        conta01.sacar(350.00);

        conta02.depositar(500.00);

        System.out.println("========== CONTA 01 ==========");
        conta01.exibirDados();
        System.out.println();
        System.out.println("========== CONTA 02 ==========");
        conta02.exibirDados();

        System.out.println();
        System.out.println("========== TESTES DE VALIDAÇÃO ==========");
        conta01.depositar(-100);
        conta01.sacar(5000);
        conta02.depositar(0);
        conta02.sacar(-50);

        conta01.depositar(Double.NaN);
        conta01.depositar(Double.POSITIVE_INFINITY);
        conta01.sacar(Double.NaN);
        conta01.setTitular("   ");
        conta01.setNumeroConta(0);

        System.out.println();
        System.out.println("========== SALDOS APÓS TESTES INVÁLIDOS ==========");
        Locale ptBr = Locale.forLanguageTag("pt-BR");
        System.out.println(String.format(ptBr, "%s: R$ %.2f", conta01.getTitular(), conta01.getSaldo()));
        System.out.println(String.format(ptBr, "%s: R$ %.2f", conta02.getTitular(), conta02.getSaldo()));

        System.out.println();
        System.out.println("========== DESAFIO EXTRA: TRANSFERÊNCIA ==========");
        conta01.transferir(conta02, 150.00);
        conta01.transferir(null, 50.00);
        conta01.transferir(conta02, -20.00);
        conta01.transferir(conta02, Double.NaN);
        conta01.transferir(conta02, 10000.00);

        System.out.println(String.format(ptBr, "%s: R$ %.2f", conta01.getTitular(), conta01.getSaldo()));
        System.out.println(String.format(ptBr, "%s: R$ %.2f", conta02.getTitular(), conta02.getSaldo()));
    }
}
