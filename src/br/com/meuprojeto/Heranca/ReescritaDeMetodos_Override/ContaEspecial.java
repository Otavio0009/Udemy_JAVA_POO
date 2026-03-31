package br.com.meuprojeto.Heranca.ReescritaDeMetodos_Override;

public class ContaEspecial extends ContaBanco {
    private double limite;

    public ContaEspecial(String cliente, int numConta, double saldo, double limite) {
        super(cliente, numConta, saldo);
        this.limite = limite;
    }

    public void sacar(double valor) {

        if (((this.getSaldo() + this.limite) - valor) <= 0) {

            System.out.println("Esedeu o seu limite!");
        } else {

            this.setSaldo(this.getSaldo() - valor);
        }
    }

    public double getLimite() {return limite;}

    public void setLimite(double limite) {this.limite = limite;}


}
