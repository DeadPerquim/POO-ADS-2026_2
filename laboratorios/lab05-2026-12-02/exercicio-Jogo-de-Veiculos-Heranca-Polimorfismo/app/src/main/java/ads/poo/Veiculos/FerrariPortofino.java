package ads.poo.Veiculos;

public class FerrariPortofino extends Veiculo implements Conversivel {
    private boolean capotaAberta;
    private boolean controleDeEstabilidade;

    public FerrariPortofino(String id){
        super(id);
        this.capotaAberta = false;
        this.controleDeEstabilidade = true;

    }


    @Override
    public boolean abrirCapota() {
        if (getVelocidadeAtual() == 0){
            this.capotaAberta = true;
            return true;
        }
        return false;
    }

    @Override
    public boolean fecharCapota() {
        if (getVelocidadeAtual() == 0){
            this.capotaAberta = false;
            return true;
        }
        return false;
    }

    public void ligarControleDeEstabilidade() {
        this.controleDeEstabilidade = true;
    }
    public void desligarControleDeEstabilidade(){
        this.controleDeEstabilidade = false;
    }
}
