package atividades.Execercio22;

public class Pratocarne {

    private String nome;
    private double preco;
    private String Acompanhamento;


    //construtor com dois parametros
    public Pratocarne(String nome, double preco,String Acompanhamento) {
        this.nome = nome;   
        this.preco = preco;
        this.Acompanhamento = Acompanhamento;
    }

    
    public String getNome() {
        return nome;
    }


    public double getPreco() {
        return preco;
    }


    public String getAcompanhamento() {
        return Acompanhamento;
    }
    

    //metodo para mostrar os detalhes das variaveis
    public void mostrarCarne(){
       System.out.println("Nome do prato: "+ nome);
       System.out.println("preco do prato: "+ preco);
       System.out.println("Acompanhamento: "+ Acompanhamento);
       System.out.println("-------------");
    }
}
