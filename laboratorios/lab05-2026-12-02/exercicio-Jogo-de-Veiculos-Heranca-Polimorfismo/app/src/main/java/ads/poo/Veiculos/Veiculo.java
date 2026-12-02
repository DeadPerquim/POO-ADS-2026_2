package ads.poo.Veiculos;

public abstract class Veiculo {
    private String id;
    private double velocidadeAtual;

    public static final double VELOCIDADE_MAXIMA = 200;

    public Veiculo(String id){
        this.id = id;
        this.velocidadeAtual = 0.0;

    }

    public void acelerar(double intensidade){
        if(intensidade > 0){
            this.velocidadeAtual += intensidade;
            if (this.velocidadeAtual > VELOCIDADE_MAXIMA){
                this.velocidadeAtual = VELOCIDADE_MAXIMA;
            }
        }
    }

    public void frear(double intensidade){
        if(intensidade > 0 ){
            this.velocidadeAtual -= intensidade;
            if (this.velocidadeAtual < 0){
                this.velocidadeAtual = 0.0;
            }
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public void setVelocidadeAtual(double velocidadeAtual) {
        this.velocidadeAtual = velocidadeAtual;
    }

    @Override public String toString() {
        return String.format("[%s] ID: %s | Vel: %.1f km/h", getClass().getSimpleName(), this.id, this.velocidadeAtual);
    }
}
