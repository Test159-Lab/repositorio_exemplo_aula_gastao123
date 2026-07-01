public class Termometro {
    private double temperatura;

    // Construtor padrão
    public Termometro() {
        this.temperatura = 20.0;
    }

    // Getter
    public double getTemperatura() {
        return this.temperatura;
    }

    // Setter com encapsulamento e proteção
    public void setTemperatura(double temperatura) {
        if (temperatura >= -10.0 && temperatura <= 50.0) {
            this.temperatura = temperatura;
            System.out.println("Temperatura alterada para: " + temperatura + "°C");
        } else {
            System.out.println("AVISO: Temperatura de " + temperatura + "°C está fora dos limites suportados pelo laboratório (-10°C a 50°C). Alteração ignorada!");
        }
    }
}
