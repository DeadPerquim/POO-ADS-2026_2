package ads.poo.Veiculos;

public class ChevroletS10 extends Veiculo implements TracaoIntegral {
    private boolean cacambaAberta;
    private boolean tracaoIntegral;

    ChevroletS10(String id){
        super(id);
        this.cacambaAberta = false;
        this.tracaoIntegral = false;
    }

}
