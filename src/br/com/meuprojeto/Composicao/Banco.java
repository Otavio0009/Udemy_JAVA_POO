package br.com.meuprojeto.Composicao;

public class Banco {
    private ContaCorrente[] conta;
    private Poupanca[] poupanca;
    private int numContaCorrente, numPoupanca;

    public void iniciaBanco() {
        conta = new ContaCorrente[100];
        poupanca = new Poupanca[100];
        numContaCorrente = 1;
        numPoupanca = 1;
    }

    public void abreContaCorrente() {
        conta[numContaCorrente] = new ContaCorrente();
        numContaCorrente++;
    }

    public void abrePoupanca() {
        poupanca[numPoupanca] = new Poupanca();
        numPoupanca++;
    }

    public void falencia() {
        for (int i = 0; i < 10; i++) {
            poupanca[i] = null;
            conta[i] = null;
        }

        System.out.println("Faliu!");
    }
}
