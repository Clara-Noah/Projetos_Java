package atividades.Execercio22;

public class Entrada {

    private String nome;
    private double preco;
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    //construtor com dois parametros
    public Entrada(String nome, double preco) {
        this.nome = nome;   
        this.preco = preco;
    }
    //metodo para mostrar os detalhes das variaveis
    public void mostrarosDetalhes(){
       System.out.println("Nome do prato: "+ nome);
       System.out.println("preco do prato: "+ preco);
       System.out.println("-------------");
    }

  
}
