package br.com.meuprojeto.Heranca.ReescritaDeMetodos_Override;

public class ContaPoupanca extends ContaBanco{
    private int diaDeRendimento;

    public ContaPoupanca(String cliente, int numConta, double saldo, int diaDeRendimento) {
        super(cliente, numConta, saldo);
        this.diaDeRendimento = diaDeRendimento;
    }

    public int getDiaDeRendimento() {
        return diaDeRendimento;
    }
    public void setDiaDeRendimento(int diaDeRendimento) {
        this.diaDeRendimento = diaDeRendimento;
    }

    public void cacularNovoSaldo(double taxa) {
        if (this.getDiaDeRendimento() > 10) {
            this.setSaldo(this.getSaldo() * taxa);
        } else {
            this.setSaldo((this.getSaldo() * taxa) + 1);
        }
    }

}
