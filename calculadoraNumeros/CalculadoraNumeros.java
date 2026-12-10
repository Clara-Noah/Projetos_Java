package calculadoraNumeros;

import java.util.ArrayList;

public class CalculadoraNumeros {
    ArrayList<Integer> numeros = new ArrayList<>();
    
    int total = 0;

    //metodo1
    public void procurarNumeros(){

        for(int numero = 1; numero <= 1000; numero++){
                if(numero % 3 == 0 && numero % 5 == 0){
                    numeros.add(numero);
                    
                }else if(numeros.size() == 5){
                    break;
                }
            }
    }

    //metodo2
    public void mostrarNumeros(){
        for(int numero: numeros)
            System.out.println("numero: " + numero);
    }

    //metodo3
    public int calcularsoma(){
        for(int numero: numeros)
            total += numero;
  
        return total;
    }
}
