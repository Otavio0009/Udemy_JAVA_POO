package br.com.meuprojeto.Composicao;

public class ContaCorrente {
    private float saldo;
    private float chequeEspecial;

    public void depositar() {
        this.saldo += 100.0f;
        System.out.println("Saldo atual: " + this.saldo);
    }

    public void  sacar() {
        this.saldo -= 100.0f;
        System.out.println("Saldo atual: " + this.saldo);

    }

    public void extrato() {

    }
}
