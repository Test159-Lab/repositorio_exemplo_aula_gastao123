public class Carro {
    private double velocidade;

    public Carro() {
        this.velocidade = 0.0;
    }

    public void aumentarVelocidade(double incremento) {
        this.velocidade += incremento;
    }

    public double getVelocidade() {
        return velocidade;
    }
}
