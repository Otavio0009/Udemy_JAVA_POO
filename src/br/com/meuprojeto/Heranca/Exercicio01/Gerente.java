package br.com.meuprojeto.Heranca.Exercicio01;

public class Gerente extends Funcionario {
    private int senha;
    private int tempoEmpresa;

    public int getSenha() {
        return senha;
    }

    public void setSenha(int senha) {
        this.senha = senha;
    }

    public int getTempoEmpresa() {
        return tempoEmpresa;
    }

    public void setTempoEmpresa(int tempoEmpresa) {
        this.tempoEmpresa = tempoEmpresa;
    }
}
