package calculadoraNumeros;

import java.util.ArrayList;

public class Exercicio18 {
    public static void main(String[] args) {
        
        ArrayList<Integer> numeros = new ArrayList<>();
    
        int total = 0;

            for(int numero = 1; numero <= 1000; numero++){
                if(numero % 3 == 0 && numero % 5 == 0){
                    //adicionar os numeros no arraylist
                    numeros.add(numero);
                    total += numero;
  
                    System.out.println("numeros guardados:  " + numero);
                    //size verifica o tamanho do arraylist
                }else if(numeros.size() == 5){
                    break;
                }
            }
       
            System.out.println("lista dos numeros encontrados:  " + numeros);
            System.out.println("total da soma: " + total);
           
    }
} 
