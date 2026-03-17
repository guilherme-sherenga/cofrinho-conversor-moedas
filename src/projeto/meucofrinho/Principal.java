package projeto.meucofrinho;

import java.util.Scanner;

// aqui é a classe principal, onde roda o programa
public class Principal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        int opcao = -1;

        // loop principal do menu
        while (opcao != 0) {
            System.out.println("\n=== MEU COFRINHO ===");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Calcular total convertido para Real");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {
            
            	// adicionar moeda
                case 1:
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    System.out.print("Tipo: ");
                    int tipo = sc.nextInt();

                    System.out.print("Valor: ");
                    double v = sc.nextDouble();

                    // cria a moeda escolhida
                    if (tipo == 1) cofrinho.adicionar(new Real(v));
                    else if (tipo == 2) cofrinho.adicionar(new Dolar(v));
                    else if (tipo == 3) cofrinho.adicionar(new Euro(v));
                    else System.out.println("Tipo inválido!");

                    break;

                // opção para remover moeda
                case 2:
                    cofrinho.listar();
                    System.out.print("Digite o índice da moeda: ");
                    int idx = sc.nextInt();
                    cofrinho.remover(idx);
                    break;

                // opção para listar moeda
                case 3:
                    cofrinho.listar();
                    break;

                // opção para mostrar o total convertido
                case 4:
                	System.out.println("Total em reais: R$ " + cofrinho.calcularTotal());
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}