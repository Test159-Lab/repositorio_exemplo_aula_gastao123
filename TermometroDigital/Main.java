public class Main {
    public static void main(String[] args) {
        System.out.println("--- TESTE DO TERMÔMETRO DIGITAL ---");
        Termometro termometro = new Termometro();
        System.out.println("Temperatura inicial padrão: " + termometro.getTemperatura() + "°C");

        // Mudando para um valor válido
        System.out.println("\nTentando mudar para 25.5°C (Válido):");
        termometro.setTemperatura(25.5);
        System.out.println("Temperatura no sistema: " + termometro.getTemperatura() + "°C");

        // Tentando mudar para um valor inválido (Acima do limite)
        System.out.println("\nTentando mudar para 55.0°C (Inválido):");
        termometro.setTemperatura(55.0);
        System.out.println("Temperatura no sistema: " + termometro.getTemperatura() + "°C");

        // Tentando mudar para um valor inválido (Abaixo do limite)
        System.out.println("\nTentando mudar para -15.0°C (Inválido):");
        termometro.setTemperatura(-15.0);
        System.out.println("Temperatura no sistema: " + termometro.getTemperatura() + "°C");
    }
}
