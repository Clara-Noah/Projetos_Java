package atividades.Execercio22;

import java.util.Scanner;

public class Menu {
    private int idade;

    //construtor
    public Menu(int idade){
        this.idade = idade;
    } 

    public void menuAdulto(Scanner input, Entrada e1, Entrada e2, Pratocarne pc1, Pratocarne pc2, Pratopeixe pp1, Pratopeixe pp2, Sobremesa s1, Sobremesa s2, Bebida b1, Bebida b2, Encomenda enc1, Mensagem m1){
        int opcao;

        int opcaoSair;

        if(idade < 18){
            opcaoSair = 5;
        }else{
            opcaoSair = 6;
        }

        do{
            System.out.println("\n =========== MENU ============");
            System.out.println("1 - Entradas");
            System.out.println("2 - prato de carne");
            System.out.println("3-  prato de peixe");
            System.out.println("4 - sobremesa");


            if(idade >= 18){
                System.out.println("5 - bebidas");
            }

            System.out.println(opcaoSair + " - sair");
            System.out.println("escolha uma opção:  ");
            opcao = input.nextInt();

                switch (opcao) {
        case 1:
            escolherEntrada(input, enc1, e1, e2);
            break;
        case 2:
            escolherCarne(input, enc1, pc1, pc2);
            break;
        case 3:
            escolherPeixe(input, enc1, pp1, pp2);
            break;
        case 4:
            escolherSobremesa(input, enc1, s1, s2);
            break;
        case 5:
            if(idade >= 18){
                escolherBebida(input, enc1, b1, b2);
            }else{
                m1.Mostrardespedida();
            }
            break;
        case 6:
            if(idade >= 18){
                m1.Mostrardespedida();
            }else{
                m1.mostrarErrocriancas();
            }
            break;
        default:
            m1.MostrarErro();
        }
    }while(opcao != opcaoSair);
    }


    public void mostrarBebidas(){
        System.out.println("5 - carta de vinho");
    }

    public void escolherEntrada(Scanner input, Encomenda encomenda, Entrada e1, Entrada e2){
        System.out.println("**** lista de entradas:   ");
        System.out.println("1 - sopa");
        System.out.println("2 - pão");

        System.out.println("escolha uma opção:  ");
        int escolha = input.nextInt();
        double preco = 0;

        switch(escolha){
            case 1:
                preco = e1.getPreco();
                break;
            case 2:
                preco = e2.getPreco();
                break;
            default:
                System.out.println("entrada invalida"); 
                return;   
        }

        System.out.println("quantidade:  ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
        System.out.println("encomenda adicionada");
    }



    public void escolherCarne(Scanner input, Encomenda encomenda, Pratocarne pc1, Pratocarne pc2){
        System.out.println("**** lista de carnes:   ");
        System.out.println("1 - carne de aranha frita");
        System.out.println("2 - kebab de espirito de formiga");

        System.out.println("escolha uma opção:  ");
        int escolha = input.nextInt();
        double preco = 0;

        switch(escolha){
            case 1:
                preco = pc1.getPreco();
                break;
            case 2:
                preco = pc2.getPreco();
                break;
            default:
                System.out.println("prato invalido"); 
                return;   
        }

        System.out.println("quantidade:  ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
        System.out.println("encomenda adicionada");

    }

public void escolherPeixe(Scanner input, Encomenda encomenda, Pratopeixe pp1, Pratopeixe pp2){
        System.out.println("**** lista de peixes:   ");
        System.out.println("1 - peixe tartaruga");
        System.out.println("2 - atum de alga");

        System.out.println("escolha uma opção:  ");
        int escolha = input.nextInt();
        double preco = 0;

        switch(escolha){
            case 1:
                preco = pp1.getPreco();
                break;
            case 2:
                preco = pp2.getPreco();
                break;
            default:
                System.out.println("prato invalido"); 
                return;   
        }

        System.out.println("quantidade:  ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
        System.out.println("encomenda adicionada");

    }

public void escolherSobremesa(Scanner input, Encomenda encomenda, Sobremesa s1, Sobremesa s2){
        System.out.println("**** lista de sobremesa:   ");
        System.out.println("1 - pudin");
        System.out.println("2 - mousse de chocolate");

        System.out.println("escolha uma opção:  ");
        int escolha = input.nextInt();
        double preco = 0;

        switch(escolha){
            case 1:
                preco = s1.getPreco();
                break;
            case 2:
                preco = s2.getPreco();
                break;
            default:
                System.out.println("sobremesa invalida"); 
                return;   
        }

        System.out.println("quantidade:  ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
        System.out.println("encomenda adicionada");

    }


public void escolherBebida(Scanner input, Encomenda encomenda, Bebida b1, Bebida b2){

        if(idade < 18){
            System.out.println(" bebidas indesponiveis para menors de idade");
            return;
        }

        System.out.println("**** lista de bebidas:   ");
        System.out.println("1 - cerveja");
        System.out.println("2 - coca cola");

        System.out.println("escolha uma opção:  ");
        int escolha = input.nextInt();
        double preco = 0;
        Bebida bebidaEscolhida;

        switch(escolha){
            case 1:
                bebidaEscolhida = b1;
                break;
            case 2:
                bebidaEscolhida = b2;
                break;
            default:
                System.out.println("bebida invalida"); 
                return;   
        }

        if(bebidaEscolhida.isAcoollica() && idade < 18){
            System.out.println("bebida não permitida");
            return;
        }

        System.out.println("quantidade:  ");
        int quantidade = input.nextInt();

        encomenda.adicionarProduto(preco, quantidade);
        System.out.println("encomenda adicionada");

    }

}
