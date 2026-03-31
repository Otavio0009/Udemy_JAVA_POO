package br.com.meuprojeto.Agregacao;

public class Venda {
    private Comprador c;
    private Vendedor v;
    private Produto p;

    public Comprador getC() {
        return c;
    }

    public void setC(Comprador c) {
        this.c = c;
    }

    public Vendedor getVededor() {
        return v;
    }

    public void setV(Vendedor v) {
        this.v = v;
    }

    public Produto getP() {
        return p;
    }

    public void setP(Produto p) {
        this.p = p;
    }

    public void concretizaVenda() {
        System.out.println("Venda efetuada");
        this.c.setVerba(this.c.getVerba() - this.p.getPreco());
        this.v.setComissao(this.v.getComissao() + (this.p.getPreco() * 0.1f));
        this.p.vendido();
    }

    public void cancelaVenda() {
        System.out.println("Venda cancelada");
    }

}
