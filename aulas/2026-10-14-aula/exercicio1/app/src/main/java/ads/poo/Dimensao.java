package ads.poo;

public class Dimensao {
    private double altura;
    private double largura;
    private double profundidade;

    public Dimensao(double altura, double largura, double profundidade) {
        this.altura = altura;
        this.largura = largura;
        this.profundidade = profundidade;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("** Classe Dimensao: **\n");
        sb.append("\tAltura: ").append(altura).append("\n");
        sb.append("\tLargura: ").append(largura).append("\n");
        sb.append("\tProfundidade: ").append(profundidade).append("\n");
        return sb.toString();
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public double getProfundidade() {
        return profundidade;
    }

    public void setProfundidade(double profundidade) {
        this.profundidade = profundidade;
    }
}
