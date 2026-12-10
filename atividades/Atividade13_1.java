package atividades;
import java.util.Scanner;
public class Atividade13_1 {
     public static void main(String[] args) {
                
            Scanner input = new Scanner(System.in);

               System.out.print("primeiro digito: ");
               double num1 = input.nextDouble();

               System.out.print("segundo digito: ");
               double num2 = input.nextDouble();

               System.out.println("+, -, *, /");
              
               System.out.print("-->  ");
               char calculo = input.next().charAt(0);

               double resultado;

               switch (calculo) {
                case '+':
                    resultado = num1 + num2;
                    break;
                case '-':
                    resultado = num1 - num2;
                    break;
                case '*':
                    resultado = num1 * num2;
                    break;
                case '/':
                    if(num2 != 0){
                        resultado = num1 / num2;
                    }else{
                        System.out.print("dividir por zero não é possivel");
                        input.close();
                        return;
                    }
                    break;
                default:
                    System.out.println("operação invalida");
                    input.close();
                    return;
               }   
                 System.out.print("resultado " + resultado);
            input.close();
     }
}

