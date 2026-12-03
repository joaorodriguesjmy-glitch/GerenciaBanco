import java.util.Scanner;

public class GerenciaBanco {

    private static class ContaBancaria {
        private String nome;
        private String sobrenome;
        private String cpf;
        private double saldo;

        public ContaBancaria(String nome, String sobrenome, String cpf) {
            this.nome = nome;
            this.sobrenome = sobrenome;
            this.cpf = cpf;
            this.saldo = 0;
        }

        public double getSaldo() {
            return this.saldo;
        }

        public void depositar(double valor) {
            saldo += valor;
            System.out.println("Deposito de R$ " + valor + " realizado com sucesso");
        }

        public void sacar(double valor) {
            if (valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque de R$ " + valor + " realizado com sucesso");
            } else {
                System.out.println("Saldo insuficiente");
            }
        }
    }

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = leia.nextLine();

        System.out.println("Digite seu sobrenome: ");
        String sobrenome = leia.nextLine();

        System.out.println("Digite seu CPF: ");
        String cpf = leia.nextLine();

        ContaBancaria conta = new ContaBancaria(nome, sobrenome, cpf);
        int opcao;

        do {
            exibirMenu();
            opcao = leia.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Ola, " + nome + ". Seu saldo: R$ " + conta.getSaldo());
                    break;
                case 2:
                    System.out.println("Digite o valor a ser depositado: ");
                    double valorDeposito = leia.nextDouble();
                    conta.depositar(valorDeposito);
                    System.out.println("Seu saldo atual: R$ " + conta.getSaldo());
                    break;
                case 3:
                    System.out.println("Digite o valor a ser sacado: ");
                    double valorSaque = leia.nextDouble();
                    conta.sacar(valorSaque);
                    System.out.println("Seu saldo atual: R$ " + conta.getSaldo());
                    break;
                case 4:
                    System.out.println("Obrigado, tchau!!");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 4);

        leia.close();
    }

    public static void exibirMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Realizar deposito");
        System.out.println("3. Realizar saque");
        System.out.println("4. Encerrar");
        System.out.println("Escolha uma opcao:");
    }
}



