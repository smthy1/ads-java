import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cofrinho cofrinho = new Cofrinho();
        Scanner scanner = new Scanner(System.in); //instancia um scanner para capturar a escolha do usuário

        int options = 1;
        while (options != 0) {
            System.out.println("Cofrinho:");
            System.out.println("1 - Adicionar Moeda");
            System.out.println("2 - Remover Moeda");
            System.out.println("3 - Listar Moedas");
            System.out.println("4 - Calcular total convertido para Real");
            System.out.println("0 - Encerrar");

            //captura a escolha do usuário
            options = scanner.nextInt();

            if (options == 1) {
                int escolhaMoeda = 0;
                while (escolhaMoeda < 1 || escolhaMoeda > 3) {
                    System.out.println("Escolha a moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dolar");
                    System.out.println("3 - Euro");

                    escolhaMoeda = scanner.nextInt();

                    if (escolhaMoeda == 1) {
                        System.out.println("Informe o valor:");
                        double valorMoeda = scanner.nextDouble();
                        cofrinho.adicionar(escolhaMoeda, valorMoeda);
                    } else if (escolhaMoeda == 2) {
                        System.out.println("Informe o valor:");
                        double valorMoeda = scanner.nextDouble();
                        cofrinho.adicionar(escolhaMoeda, valorMoeda);
                    } else if (escolhaMoeda == 3) {
                        System.out.println("Informe o valor:");
                        double valorMoeda = scanner.nextDouble();
                        cofrinho.adicionar(escolhaMoeda, valorMoeda);
                    }
                }
            }

            if (options == 2) {
                int escolhaMoeda = 0;

                while (escolhaMoeda < 1 || escolhaMoeda > 3) {
                    System.out.println("Escolha a moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dolar");
                    System.out.println("3 - Euro");
                    escolhaMoeda = scanner.nextInt();

                    if (escolhaMoeda == 1) {
                        System.out.println("Informe o valor:");
                        double valorMoeda = scanner.nextDouble();
                        cofrinho.remover(escolhaMoeda, valorMoeda);
                    } else if (escolhaMoeda == 2) {
                        System.out.println("Informe o valor:");
                        double valorMoeda = scanner.nextDouble();
                        cofrinho.remover(escolhaMoeda, valorMoeda);
                    } else if (escolhaMoeda == 3) {
                        System.out.println("Informe o valor:");
                        double valorMoeda = scanner.nextDouble();
                        cofrinho.remover(escolhaMoeda, valorMoeda);
                    }
                }
            }

            if (options == 3) {
                cofrinho.listagemMoedas();
            }

            if (options == 4) {
                System.out.println("=================================================");
                System.out.print("Total convertido para reais: R$");
                System.out.print(cofrinho.totalConvertido());
                System.out.println();
                System.out.println("=================================================");
            }
        }
    }
}
