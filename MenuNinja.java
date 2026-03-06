package exercicios;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuNinja{
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcaoSelecionada;
        String nomeNinja;
        boolean programaAtivo = true;
        ArrayList<String> ninjas = new ArrayList<>();

        while(programaAtivo) {

            System.out.println("\n===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Listar Ninjas");
            System.out.println("3. Remover Ninja");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcaoSelecionada = sc.nextInt();
            sc.nextLine();

            switch (opcaoSelecionada) {
                case 1:
                    System.out.println("Escreva o nome do ninja");
                    nomeNinja = sc.nextLine();
                    ninjas.add(nomeNinja);

                    do {
                        System.out.println("Quer cadastrar outro ninja?");
                        System.out.println("1 - Sim");
                        System.out.println("2 - Não");
                        opcaoSelecionada = sc.nextInt();
                        sc.nextLine();

                        if (opcaoSelecionada == 2)
                            break;

                        if (opcaoSelecionada == 1) {
                            System.out.println("Escreva o nome do ninja");
                            nomeNinja = sc.nextLine();
                            ninjas.add(nomeNinja);
                        }

                    } while (opcaoSelecionada == 1);
                    break;

                case 2:
                    if (ninjas.isEmpty()) {
                        System.out.println("A lista está vazia.");
                        break;
                    } else
                        System.out.println(ninjas);
                    break;

                case 3:
                    if (ninjas.isEmpty()) {
                        System.out.print("Não há ninjas cadastrados.");
                        break;
                    } else

                        do {

                            if (ninjas.isEmpty()){
                                System.out.print("A lista está vazia");
                                break;
                            }

                            System.out.println(ninjas);
                            System.out.print("Escreva o nome do ninja que você deseja remover: ");
                            nomeNinja = sc.nextLine();

                            if ((ninjas.contains(nomeNinja))) {
                                ninjas.remove(nomeNinja);
                                System.out.printf("O ninja %s foi removido com sucesso!", nomeNinja);
                                System.out.println();

                            } else {
                                System.out.println("Nome do ninja não existe ou já foi removido.");
                            }

                            System.out.println("Deseja remover outro ninja?");
                            System.out.println("1 - Sim");
                            System.out.println("2 - Não");
                            opcaoSelecionada = sc.nextInt();
                            sc.nextLine();

                        }
                        while (opcaoSelecionada == 1);

                    break;

                case 4:
                    System.out.println("Encerrando o menu...");
                    System.exit(0);

                default:
                    System.out.println("Opção inválida, digite uma opção válida:");
                    break;
            }
        }
    }
}

