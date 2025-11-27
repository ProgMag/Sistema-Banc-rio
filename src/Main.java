import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Qual o seu saldo atualmente? ");
        double saldo = sc.nextDouble();
        String tipo = "Corrente";
        int opcao = 0;

        System.out.println("***********");
        System.out.println("\nCliente: " + nome);
        System.out.println("Saldo: " + saldo);
        System.out.println("Conta: " + tipo);
        System.out.println("\n***********");
        System.out.println("Operações");

        while (opcao != 4) {
            System.out.println("""
                    1- Consultar saldos
                    2- Transferir valor
                    3- Receber valor
                    4- sair
                    """);

            System.out.println("Digite a opção desejada");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Saldo atual: " + saldo);
            } else if (opcao == 2) {
                System.out.println("Qual valor voce deseja transferir?");
                double valor = sc.nextDouble();
                if (valor > saldo) {
                    System.out.println("Não é possível realizar a transferência");
                } else {
                    saldo -= valor;
                    System.out.println("Sua transferência foi de " + valor);
                    System.out.println("Saldo atualizado: " + saldo);
                }
            } else if (opcao == 3) {
                System.out.println("Qual valor você deseja receber?");
                double valor = sc.nextDouble();
                saldo += valor;
                System.out.println("O valor recebido foi de " + valor);
                System.out.println("Saldo atualizado " + saldo);
            } else if (opcao != 4) {
                System.out.println("Opção inválida. Digite as opções listadas a cima");
            }
        }
        sc.close();
    }
}






