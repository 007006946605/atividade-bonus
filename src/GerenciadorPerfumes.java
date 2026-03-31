/*
 
 */

/**
 *
 * @author aluno.saolucas
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class GerenciadorPerfumes {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> perfumes = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Perfume");
            System.out.println("2 - Alterar Perfume");
            System.out.println("3 - Excluir Perfume");
            System.out.println("4 - Listar Perfumes");
            System.out.println("5 - Quantidade de Perfumes");
            System.out.println("6 - Limpar Lista");
            System.out.println("7 - Pesquisar Perfume");
            System.out.println("8 - Ordenar Lista");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                
                case 1:
                    System.out.print("Digite o nome do perfume: ");
                    String novo = scanner.nextLine();
                    perfumes.add(novo);
                    System.out.println("Perfume cadastrado com sucesso!");
                    break;

               
                case 2:
                    System.out.print("Digite o nome do perfume a alterar: ");
                    String antigo = scanner.nextLine();

                    if (perfumes.contains(antigo)) {
                        int index = perfumes.indexOf(antigo);

                        System.out.print("Digite o novo nome: ");
                        String atualizado = scanner.nextLine();

                        perfumes.set(index, atualizado);
                        System.out.println("Perfume alterado com sucesso!");
                    } else {
                        System.out.println("Perfume não encontrado.");
                    }
                    break;

                
                case 3:
                    System.out.print("Digite o nome do perfume a excluir: ");
                    String excluir = scanner.nextLine();

                    if (perfumes.contains(excluir)) {

                        System.out.print("Tem certeza que deseja excluir? (S/N): ");
                        String confirmacao = scanner.nextLine();

                        if (confirmacao.equalsIgnoreCase("S")) {
                            perfumes.remove(excluir);
                            System.out.println("Perfume removido com sucesso!");
                        } else {
                            System.out.println("Operação cancelada.");
                        }

                    } else {
                        System.out.println("Perfume não encontrado.");
                    }
                    break;

               
                case 4:
                    if (perfumes.isEmpty()) {
                        System.out.println("Lista vazia.");
                    } else {
                        System.out.println("Lista de perfumes:");
                        for (String p : perfumes) {
                            System.out.println("- " + p);
                        }
                    }
                    break;

                
                case 5:
                    System.out.println("Quantidade de perfumes: " + perfumes.size());
                    break;

                
                case 6:
                    System.out.print("Tem certeza que deseja limpar a lista? (S/N): ");
                    String limpar = scanner.nextLine();

                    if (limpar.equalsIgnoreCase("S")) {
                        perfumes.clear();
                        System.out.println("Lista limpa com sucesso!");
                    } else {
                        System.out.println("Operação cancelada.");
                    }
                    break;

               
                case 7:
                    System.out.print("Digite o nome do perfume para pesquisar: ");
                    String busca = scanner.nextLine();

                    if (perfumes.contains(busca)) {
                        System.out.println("Perfume encontrado!");
                    } else {
                        System.out.println("Perfume não encontrado.");
                    }
                    break;
                      
                case 8:
                    if (perfumes.isEmpty()) {
                        System.out.println("Lista vazia.");
                    } else {

                        ArrayList<String> copiaOriginal = new ArrayList<>(perfumes);

                        Collections.sort(perfumes);

                        System.out.println("\nLista ordenada:");
                        for (String p : perfumes) {
                            System.out.println("- " + p);
                        }

                        System.out.println("\nLista original:");
                        for (String p : copiaOriginal) {
                            System.out.println("- " + p);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}