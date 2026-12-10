package execercios_exemplo;

import java.util.Scanner;
public class ExMatriz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //cria um objeto da matriz com 2 linhas e 3 colunas
        int matrizDeNumeros[][] = new int[2][3];  
        
        //Preencher a matriz(matrix)
        for(int i = 0; i<2; i++){
            for(int j = 0; j<3; j++){
                System.out.println("Insira os numeros");
                matrizDeNumeros[i][j]= input.nextInt();
            }
        }

        System.out.println("matriz original:");
        for(int i =0; i<2;i++){
            for(int j = 0; j<3; j++){
             System.out.print(matrizDeNumeros[i][j]+ "\t");   
            }
            System.out.println();
        }

        System.out.println("matriz inversa:");
        for(int i = 1 ; i>=0; i--){
            for(int j = 2; j>= 0; j--){
                System.out.print(matrizDeNumeros[i][j]+ "\t");
            }
            System.out.println();
        }
            
         input.close();
    }
}
