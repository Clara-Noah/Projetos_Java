package atividades;
import java.util.Scanner;
public class Atividade5_1 {
     public static void main(String[] args) {
                
            Scanner input = new Scanner(System.in);

               System.out.println("insere um dia da semana com o numero de 1 a 7");

               int dia = input.nextInt();

               switch(dia){
                    case 1:
                         System.out.println("segunda feira");
                         break;
                    case 2:
                         System.out.println("terca feira");
                         break;
                    case 3:
                         System.out.println("quarta feira");
                         break;
                    case 4:
                         System.out.println("quinta feira");
                         break;
                    case 5:
                         System.out.println("sexta feira");
                         break;     
                    case 6:
                         System.out.println("sabado feira");
                         break;
                    case 7:
                         System.out.println("domingo feira");
                         break;
                    default:
                         System.out.print("invalido");     
                         break;
               }
            input.close();

     }
}
