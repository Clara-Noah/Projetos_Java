package atividades;
import java.util.Scanner;
public class Atividade15 {

     public static void main(String[] args) {
        
        String [] meses = {"janeiro", "fevereiro", "março", "abril", "maio", "junho", "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"};
        int [] dias = {31,28,31,30,31,30,31,31,30,31,30,31,};
        
        Scanner input = new Scanner(System.in);
        System.out.println("ano atual: ");
        int ano = input.nextInt();

        int contador = 0;

        
        for(String cada_mes: meses) {
            if(ano % 4 == 0 && ano % 100 != 0){
                dias[1] = 29;
                System.out.println("o mês " + cada_mes + " tem " + dias[contador++] + " dias");
            }else{
                System.out.println("o mês " + cada_mes + " tem " + dias[contador++] + " dias");
            }   
        }
    }   
}


