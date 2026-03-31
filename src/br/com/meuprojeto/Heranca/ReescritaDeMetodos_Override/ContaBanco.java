package br.com.meuprojeto.Heranca.ReescritaDeMetodos_Override;

public class ContaBanco {
    private String cliente;
    private int numConta;
    private double saldo;

    public ContaBanco(String cliente, int numConta, double saldo) {
        this.cliente = cliente;
        this.numConta = numConta;
        this.saldo = saldo;
    }

    public String getCliente() {return cliente;}

    public void setCliente(String cliente) {this.cliente = cliente;}

    public int getNumConta() {return numConta;}

    public void setNumConta(int numConta) {this.numConta = numConta;}

    public double getSaldo() {return saldo;}

    public void setSaldo(double saldo) {this.saldo = saldo;}

    public void sacar(double valor) {
        if (this.getSaldo() >= valor) {

            this.setSaldo(this.getSaldo() - valor);
            System.out.println("Você sacou R$ " + valor);

        } else {

            System.out.println("Saldo insuficiente");
        }
    }

    public void depositar(double valor) {
        if  (valor > 0) {

            this.setSaldo(this.getSaldo() + valor);
            System.out.println("Você fez um deposito de R$ " + valor);

        } else {
            System.out.println("Valor invalido!");
        }
    }

    public void mostrarDadosDaconta() {
        System.out.println("Cliente: " + this.getCliente());
        System.out.println("Numero da Conta: " + this.getNumConta());
        System.out.println("Saldo da Conta: " + this.getSaldo());
    }

}
