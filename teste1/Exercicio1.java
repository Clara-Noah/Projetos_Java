package teste1;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {

         //cria um novo objeto  ou seja tipo de variavel
        Scanner input = new Scanner(System.in);

        //atribuir o valor inserino pelo user numa variavel
        System.out.println("escolha entre 0 a 10");
        int nota;
        
        do{
            
             nota = input.nextInt();

            if(nota < 0 || nota > 10){
                System.out.println("nota incorreta");
            }
            
        }while(nota <= 0 || nota >= 10);
        System.out.println("nota correta");
            
        input.close();

        
        
    }
}
