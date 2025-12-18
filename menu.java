package nivelIntermediario.desafio06;

import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;

public class menu {
    Scanner sc = new Scanner(System.in);
    int opcao;
    String nome;
    int num;
    String aldeia;


    public void iniciarmenu() {
        //Criar um linkedlist
        LinkedList<Ninja> listDeNinjas = new LinkedList<Ninja>();

        //adcionar 7 ninjas
        listDeNinjas.add(new Ninja("Naruto Uzumaki", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Sasuke Uchiha", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Sakura Haruno", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Kakashi Hatake", 31, "Konoha"));
        listDeNinjas.add(new Ninja("Gaara", 17, "Areia"));
        listDeNinjas.add(new Ninja("Shikamaru Nara", 17, "Konoha"));
        listDeNinjas.add(new Ninja("Temari", 18, "Areia"));

        while (opcao != 6) {
            System.out.println("1 - adcionar ninja no inicio da lista ");
            System.out.println("2 - remover ninja no inicio da lista ");
            System.out.println("3 - Listar ninja ");
            System.out.println("4 - procurar ninja ");
            System.out.println("5 - exibir ninja ");
            System.out.println("6 - Sair");
            System.out.println("7 - Mostrar informacao espesifica do ninja");
            opcao = sc.nextInt();
            switch (opcao) {
                case 1:
                    while (true) {
                        System.out.println("Digite o nome do ninja ");
                        nome = sc.next();
                        if (nome == null || nome.matches(".*\\d.*")) {
                            System.out.println("digite um nome valido ");
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        System.out.println("qual aldeia do ninja?");
                        aldeia = sc.next();
                        sc.nextLine();
                        if (listDeNinjas.isEmpty()) {
                            System.out.println("Digite o nome valido ");
                        }
                        break;
                    }
                    System.out.println("Idade do ninja:");
                    num = sc.nextInt();
                    listDeNinjas.add(0, new Ninja(nome, num, aldeia));
                    break;
                case 2:
                    listDeNinjas.remove(0);
                    break;
                case 3:
                    int i = 1;
                    for (Ninja ninja : listDeNinjas) {
                        System.out.println(i + " " + ninja);
                        System.out.println("---------");
                        i++;
                    }
                    break;
                case 4:
                    System.out.println("Qual ninja voce deseja ver?");
                    num = lerIndiceValido(listDeNinjas, sc);
                    System.out.println(listDeNinjas.get(num - 1));
                    break;
                case 6:
                    break;
                case 5:
                    System.out.println("Ordenar a lista:");
                    System.out.println("1 - Nome");
                    System.out.println("2 - Aldeia");
                    System.out.println("3 - Idade");
                    num = sc.nextInt();
                    if (num == 1) {
                        listDeNinjas.sort(Comparator.comparing(Ninja::getNome));
                        System.out.println("----------------Lista de ninja ordem alfabetica --------------------------");
                        for (Ninja ninja : listDeNinjas) {
                            System.out.println(ninja);
                        }
                        break;
                    } else if (num == 2) {
                        listDeNinjas.sort(Comparator.comparing(Ninja::getAldeia));
                        System.out.println("----------------------Lista de aldeia ordem alfabetica ------------------------");
                        for (Ninja ninja : listDeNinjas) {
                            System.out.println(ninja);
                        }
                        break;
                    } else if (num == 3) {
                        listDeNinjas.sort(Comparator.comparing(Ninja::getIdade));
                        System.out.println("----------------------lista por idade-----------------------");
                        for (Ninja ninja : listDeNinjas) {
                            System.out.println(ninja);
                        }
                        break;
                    } else {
                        System.out.println("Digite uma opcao valida ");
                    }
                case 7:
                    System.out.println("ver dados do ninja");
                    System.out.println("1 - Nome");
                    System.out.println("2 - Aldeia");
                    System.out.println("3 - Idade");
                    num = sc.nextInt();
                    if (num == 1) {
                        System.out.println("Digite o numero do ninja de 1 a " + listDeNinjas.size());
                        num = lerIndiceValido(listDeNinjas, sc);
                        System.out.println(listDeNinjas.get(num - 1).getNome());
                    } else if (num == 2) {
                        System.out.println("Digite o numero do ninja de 1 a " + listDeNinjas.size());
                        num = lerIndiceValido(listDeNinjas, sc);
                        System.out.println(listDeNinjas.get(num - 1).getAldeia());
                    } else if (num == 3) {
                        System.out.println("Digite o numero do ninja de 1 a " + listDeNinjas.toArray().length);
                        num = lerIndiceValido(listDeNinjas, sc);
                        System.out.println(listDeNinjas.get(num - 1).getIdade());
                    } else {
                        System.out.println("Digite uma opcao valida ");
                    }
                    break;
            }

        }
    }
    public int lerIndiceValido(LinkedList<Ninja> listDeNinjas, Scanner sc) {
        int num;

        while (true) {
            num = sc.nextInt();

            if (num >= 1 && num <= listDeNinjas.size()) {
                return num; // válido → sai do método
            } else {
                System.out.println("Invalido. Digite um numero de 1 a " + listDeNinjas.size());
            }
        }
    }
}

