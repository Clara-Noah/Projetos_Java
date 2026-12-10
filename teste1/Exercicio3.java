package teste1;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String nome;
        int idade;
        double salario;
        char sexo, estado_civil;

        do{
            System.out.println("nome");
            System.out.println("deve ter mais de 3 caracteres");  
            nome = input.nextLine();

            if(nome.length() <= 3){
                 System.out.println("o nome tem de ter mais de 3 caracteres, repete"); 
            }      
        }while(nome.length() <= 3);
            
        System.out.println("olá" + nome);

        
        //idade
        
        do{
            System.out.println("insira a idade de 0 a 150:");
            idade = input.nextInt();

            if(idade < 0 || idade > 150){
                System.out.println("idade invalida");
            }
        }while(idade < 0 || idade > 150);


        //salario
        do {
            System.out.println("insira o salario que seja maior de 0:");
            salario = input.nextDouble();
            if(salario <= 0){
                System.out.println("me da um real");
            }
        }while(salario <= 0);

        //genero
        do {
            System.out.println("insira o sexo f pra feminimo/m pra masculino :");
            sexo = input.next().toLowerCase().charAt(0);

            if(sexo != 'f' && sexo != 'm'){
            System.out.println("invalido");
            }

        }while(sexo != 'f' && sexo != 'm');

        //civil

        do{
            System.out.println("insira o estado civil:");
            estado_civil = input.next().toLowerCase().charAt(0);

            if(estado_civil != 's' && estado_civil != 'c' && estado_civil != 'd' && estado_civil != 'v'){
                System.out.println("invalido");
            }
        }while(estado_civil != 's' && estado_civil != 'c' && estado_civil != 'd' && estado_civil != 'v');

        System.out.println("dadps totalmente validos");
        System.out.printf("Nome: %s %nIdade: %d %nSalario: %.2f %nSexo %c %nEstado_civil %c", nome, idade, salario, sexo, estado_civil);
        
        input.close();
          
    }
}
