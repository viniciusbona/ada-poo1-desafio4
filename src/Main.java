import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Criar a conta
        Conta conta = new Conta();

        System.out.println("Bem-vindo ao Sistema Bancário!");
        System.out.print("Digite o nome do titular da conta: ");
        conta.titular = scanner.nextLine();

        System.out.print("Digite o número da conta: ");
        conta.numero = scanner.nextInt();

        conta.saldo = 0.0;

        int opcao;
        do {
            System.out.println("\nMenu de Operações:");
            System.out.println("1. Depositar");
            System.out.println("2. Sacar");
            System.out.println("3. Transferir");
            System.out.println("4. Pagar");
            System.out.println("5. Mostrar Saldo");
            System.out.println("6. Mostrar Informações da Conta");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para depósito: ");
                    double valorDeposito = scanner.nextDouble();
                    conta.depositar(valorDeposito);
                    break;

                case 2:
                    System.out.print("Digite o valor para saque: ");
                    double valorSaque = scanner.nextDouble();
                    conta.sacar(valorSaque);
                    break;

                case 3:
                    System.out.print("Digite o valor para transferência: ");
                    double valorTransferencia = scanner.nextDouble();
                    System.out.print("Digite o número da conta destino: ");
                    int contaDestino = scanner.nextInt();
                    conta.transferir(valorTransferencia, contaDestino);
                    break;

                case 4:
                    System.out.print("Digite o valor para pagamento: ");
                    double valorPagamento = scanner.nextDouble();
                    conta.pagar(valorPagamento);
                    break;

                case 5:
                    conta.mostrarSaldo();
                    break;

                case 6:
                    conta.mostrarInformacoes();
                    break;

                case 7:
                    System.out.println("Obrigado por usar nosso sistema!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 7);

        scanner.close();
    }

}