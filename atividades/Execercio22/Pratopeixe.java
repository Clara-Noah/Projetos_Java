package atividades.Execercio22;

public class Pratopeixe {
    private String nome;
    private double preco;
    private String tipodopeixe;
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public String getTipodopeixe() {
        return tipodopeixe;
    }
    //construtor com dois parametros
    public Pratopeixe(String nome, double preco, String tipodopeixe) {
        this.nome = nome;   
        this.preco = preco;
        this.tipodopeixe = tipodopeixe;
    }
    
    
    //metodo para mostrar os detalhes das variaveis
    public void mostrarPeixe(){
       System.out.println("Nome do prato: "+ nome);
       System.out.println("preco do prato: "+ preco);
       System.out.println("tipo do peixe: " + tipodopeixe);
       System.out.println("-------------");
    }
}
