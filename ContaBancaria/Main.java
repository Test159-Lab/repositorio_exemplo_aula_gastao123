import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- CADASTRO DE CONTA BANCÁRIA ---");
        System.out.print("Nome do Cliente: ");
        String nome = scanner.nextLine();
        
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        
        System.out.print("Nome do Banco: ");
        String banco = scanner.nextLine();
        
        System.out.print("Agência: ");
        String agencia = scanner.nextLine();
        
        System.out.print("Número da Conta: ");
        String numero = scanner.nextLine();

        // Instanciação
        ContaBancaria conta = new ContaBancaria(nome, cpf, banco, agencia, numero);

        System.out.println("\nConta criada com sucesso! Saldo inicial: R$ " + String.format("%.2f", conta.getSaldo()));

        // Teste do método Sacar
        System.out.print("\nDigite o valor que deseja sacar: ");
        double valorSaque = scanner.nextDouble();
        conta.sacar(valorSaque);

        System.out.println("Saldo atual: R$ " + String.format("%.2f", conta.getSaldo()));
        
        scanner.close();
    }
}
