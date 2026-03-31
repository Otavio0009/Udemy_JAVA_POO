package br.com.meuprojeto.Agregacao;

public class Vendedor {
    private float comissao;

    public float getComissao() {
        return comissao;
    }

    public void setComissao(float comissao) {
        this.comissao = comissao;
    }

    public void vede() {
        System.out.println("Venda efetuada");
    }


}
