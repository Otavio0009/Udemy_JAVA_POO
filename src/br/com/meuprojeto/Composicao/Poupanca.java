package br.com.meuprojeto.Composicao;

public class Poupanca {
    private float saldo;

    public void depositar() {
        this.saldo += 10.0f;
        System.out.println("Saldo atual: " + this.saldo);
    }

    public void sacar() {
        this.saldo -= 10.0f;
        System.out.println("Saldo atual: " + this.saldo);
    }
}
