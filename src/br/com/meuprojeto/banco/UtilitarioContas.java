package br.com.meuprojeto.banco;

public class UtilitarioContas {

    public void imprimirContas(Conta[] contas) {

        for (int i = 0; i < contas.length; i++) {

            if (contas[i] != null) {

                System.out.println("Número da conta: " + contas[i].getNumero());

            }

        }
    }

    public void somarSaldo(Conta[] contas) {

        double soma = 0;

        for (int i = 0; i < contas.length; i++) {

            if (contas[i] != null) {

                soma += contas[i].getSaldo();

            }

        }

        System.out.println("Saldo total: " + soma);
    }
}
