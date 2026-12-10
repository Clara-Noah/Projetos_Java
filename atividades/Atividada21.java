package atividades;

import java.util.Scanner;

public class Atividada21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int matrizTrasposta[][]=new int[10][10];

        for(int i = 0; i<10 ; i++){
            for(int j= 0; j<10; j++){
                System.out.println("insira os valores");
                matrizTrasposta[i][j] = input.nextInt();
            }
        }
        System.out.println("matriz original:");
        for(int i =0; i<10;i++){
            for(int j = 0; j<10; j++){
             System.out.print(matrizTrasposta[i][j]+ "\t");   
            }
            System.out.println();
        }

        System.out.println("matriz inversa:");
        for(int i = 9 ; i>=0; i--){
            for(int j = 9; j>= 0; j--){
                System.out.print(matrizTrasposta[i][j]+ "\t");
            }
            System.out.println();
        }  
        input.close(); 
    }
}
