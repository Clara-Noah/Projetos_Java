package teste1;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("insira o nome: ");
        //pede o nome do user ao utilizador
        String nome = input.nextLine();
        String senha;
        
        
        do{
           
            System.out.println("insira a senha: ");
             senha = input.nextLine();
            
            if(nome.equals(senha)) {
                System.out.println("senha incorreta, tente mais uma vez ");
            }
        }while(nome.equals(senha));
        System.out.println("dadps validos ");

        input.close();

    }
}
