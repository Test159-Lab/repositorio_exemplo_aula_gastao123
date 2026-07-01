public class Moto {
    private double velocidade;

    public Moto() {
        this.velocidade = 0.0;
    }

    public void aumentarVelocidade(double incremento) {
        this.velocidade += incremento;
    }

    public double getVelocidade() {
        return velocidade;
    }
}
