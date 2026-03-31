package br.com.meuprojeto.Heranca.ReescritaDeMetodos_Override;

public class Contas {
    public static void main(String[] args) {
        ContaBanco contaBancaria = new ContaBanco("Otávio", 1234, 2000);

        contaBancaria.depositar(900);
        contaBancaria.sacar(3000);

        contaBancaria.mostrarDadosDaconta();

        System.out.println();

        ContaPoupanca contaPoupanca = new ContaPoupanca("Olivia", 5678, 12000, 9);

        contaPoupanca.depositar(100);

        contaPoupanca.mostrarDadosDaconta();

        System.out.println();

        ContaEspecial contaEspecial = new ContaEspecial("Osvaldo", 5678, 2000, 2000);

        contaEspecial.depositar(100);
        contaEspecial.sacar(200);
        contaEspecial.mostrarDadosDaconta();
    }
}
