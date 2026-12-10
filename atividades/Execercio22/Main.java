package atividades.Execercio22;

//import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //pedir o nome
        // Scanner input = new Scanner(System.in);

        //criar aqui a janela
        
        // System.out.println("Insira seu nome");  
        // String nome = input.nextLine();
        
        // //pedir a idade 
        // System.out.println("Insira a idade");
        // int idade = input.nextInt();
        
        // Menu menuInicial = new Menu(idade);
        // Mensagem mensagemDoUsuario = new Mensagem(nome);
        
        // //menuInicial.menu();
        // mensagemDoUsuario.Messagemdeboasvindas();
        
        
        //testa a calss entrada
        Entrada e1 = new Entrada("Sopa", 2.50);
        Entrada e2 = new Entrada("Pão", 1.50 );
        
        Pratocarne pc1 = new Pratocarne("carne de aranha frita", 20.50,"lidia maria");
        Pratocarne pc2 = new Pratocarne("kebab de espirito de formiga", 20.50,"lidia maria");
        
        
        Pratopeixe pp1 = new Pratopeixe("Peixe tartatuga", 12.50,"Peixe Tropical");
        Pratopeixe pp2 = new Pratopeixe("atum de algas", 12.50,"Peixe Tropical");
        
        
        Sobremesa s1 = new Sobremesa("pudim",12.50,false);
        Sobremesa s2 = new Sobremesa("mousse de chocolate",12.50,false);
        
        
        Bebida b1 = new Bebida("cerveja ",5.50,true);
        Bebida b2 = new Bebida("Coca cola ",7.50,false);  
        
        //testar encomendas
        Encomenda enc1 = new Encomenda();
        
        //adicionar produtos
        enc1.adicionarProduto(b2.getPreco(), 2);
        enc1.adicionarProduto(e1.getPreco(), 1);
        enc1.adicionarProduto(pc1.getPreco(), 1);
        enc1.adicionarProduto(pp1.getPreco(), 1);
        enc1.adicionarProduto(s1.getPreco(), 2);
        
        JanelaRestaurante jr1 = new JanelaRestaurante();
        jr1.criarJanela(e1, e2, pc1, pc2, pp1, pp2, s1, s2, b1, b2);

        

        // //chamada da classe do menu - menu iterativo
        // menuInicial.menuAdulto(input, e1, e2, pc1, pc2, pp1, pp2, s1, s2, b1, b2, enc1, mensagemDoUsuario);

        //input.close();
    }
}
