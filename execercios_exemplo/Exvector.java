package execercios_exemplo;

import java.util.Scanner;
public class Exvector {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numeros = new int[100];
        int contador = 0;
        int numero;
        int soma = 0;

        do{
            System.out.println("Introduzir o numero (0 para terminar)");
            numero = input.nextInt();
            
            if(numero != 0){
                numeros[contador]= numero;
                contador++;
            }
        } while(numero !=0 && contador <numeros.length);

        //percorrer o vetor e calcular a soma
        for(int num: numeros) {
            soma +=num;
        }

        System.out.println("Resto da divisao por 2"+ (soma % 2));
        input.close();

    }

}
