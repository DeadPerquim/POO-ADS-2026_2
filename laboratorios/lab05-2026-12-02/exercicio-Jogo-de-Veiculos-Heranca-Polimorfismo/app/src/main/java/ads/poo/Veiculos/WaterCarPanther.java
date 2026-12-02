package ads.poo.Veiculos;

public class WaterCarPanther extends Veiculo implements Anfibio, Conversivel, TracaoIntegral{
    private boolean rodasRecolhidas;
    private double volumeDoLastro;
    private boolean capotaAberta;
    private boolean tracaoAtivada;

    private double temperaturaMiniGeladeira;

    WaterCarPanther(String id){
        super.(id);
        this.rodasRecolhidas = false;
        this.volumeDoLastro = 0.0;
        this.capotaAberta = false;
        this.tracaoAtivada = false;
        this.temperaturaMiniGeladeira = 5.0;

    }
}
