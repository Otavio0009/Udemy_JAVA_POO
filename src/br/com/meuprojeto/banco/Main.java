package br.com.meuprojeto.banco;

public class Main {
    static void main(String[] args) {
        Conta[] c = new Conta[100];

        c[0] = new Conta("123-90", 2000);
        c[0].creditar(500);

        c[1] = new Conta("987-90", 3000);
        c[1].debitar(300);

        System.out.println(c[0].getSaldo());
        System.out.println(c[1].getSaldo());

        UtilitarioContas uc = new UtilitarioContas();

        uc.imprimirContas(c);
        uc.somarSaldo(c);

//        Conta conta = new Conta("123-90", 2000);
//
//        System.out.println("Saldo atual: " + conta.getSaldo());
//
//        conta.debitar(100);
//
//        System.out.println("Saldo depois do debito: " + conta.getSaldo());
//
//        conta.creditar(500);
//
//        System.out.println("A conta: " + conta.getNumero() + " tem o saldo de " + "R$" + conta.getSaldo() + " na conta");
//
//        System.out.println();
//
//        // Segunda conta
//
//        Conta conta2 = new Conta("123-91", 6000);
//
//        System.out.println("Saldo atual: " + conta2.getSaldo());
//
//        conta2.debitar(900);
//
//        System.out.println("Saldo depois do debito: " + conta2.getSaldo());
//
//        conta2.creditar(500);
//
//        System.out.println("A conta: " + conta2.getNumero() + " tem o saldo de " + "R$" + conta2.getSaldo() + " na conta");
    }
}
