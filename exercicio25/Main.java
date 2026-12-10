package exercicio25;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Criamos o objeto
        Scanner input = new Scanner(System.in);
        
        System.out.println("Insira o ano atual: ");
        int anoAtual = input.nextInt();
        
        System.out.println("Insira o ano de nascimento: "); 
        int anoNascimento = input.nextInt();

        //Instanciação
        //Passamos os dados para o construtor
        CalculoIdade davi = new CalculoIdade(anoNascimento, anoAtual);

        // Chamada do método
        int idade = davi.calcularIdade();
        System.out.println("O Davi tem " + idade + " anos");
      
        //Alterar variaveis iniciais
        davi.setAnoNascimento(2000);

        // Chamada do método
        idade = davi.calcularIdade();

        System.out.println("Nova idade do Davi: " + idade);
      
        input.close();
    }
}
