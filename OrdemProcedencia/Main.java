public class Main {
    public static void main(String[] args) {
        System.out.println("--- TESTE DE PROCEDÊNCIA DE MÉTODOS ---");

        // Instanciando Carro
        Carro meuCarro = new Carro();
        System.out.println("Velocidade inicial do carro: " + meuCarro.getVelocidade() + " km/h");
        meuCarro.aumentarVelocidade(50.0);
        System.out.println("Velocidade do carro após aumentar: " + meuCarro.getVelocidade() + " km/h");

        System.out.println();

        // Instanciando Moto
        Moto minhaMoto = new Moto();
        System.out.println("Velocidade inicial da moto: " + minhaMoto.getVelocidade() + " km/h");
        minhaMoto.aumentarVelocidade(70.0);
        System.out.println("Velocidade da moto após aumentar: " + minhaMoto.getVelocidade() + " km/h");
    }
}
