package ads.poo.produtos;

public class Pager extends Produto{
    private int numLinhasDisplay;

    public Pager(int codigo, String numSerie, double peso, double altura, double largura, double profundidade, int numLinhasDisplay) {
        super(codigo, numSerie, peso, altura, largura, profundidade);
        this.numLinhasDisplay = numLinhasDisplay;
    }

    public int getNumLinhasDisplay() {
        return numLinhasDisplay;
    }

    public void setNumLinhasDisplay(int numLinhasDisplay) {
        this.numLinhasDisplay = numLinhasDisplay;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("** Pager **");
        sb.append("Número de Linhas no Display: ").append(numLinhasDisplay);
        return sb.toString();
    }
}
