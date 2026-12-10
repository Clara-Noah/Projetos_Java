package atividades.Execercio22;

public class Sobremesa {
    private String nome;
    private Double preco;
    private Boolean Acucar;
    public String getNome() {
        return nome;
    }
    public Double getPreco() {
        return preco;
    }
    public Boolean getAcucar() {
        return Acucar;
    }
    //construtor com dois parametros
    public Sobremesa(String nome, double preco,boolean Acucar) {
        this.nome = nome;   
        this.preco = preco;
        this.Acucar = Acucar;
    }
    //getter - Devolve o nome
    
    

    //metodo para mostrar os detalhes das variaveis
    public void mostrarosDetalhes(){
       System.out.println("Nome do prato: "+ nome);
       System.out.println("preco do prato: "+ preco);
       if (getAcucar()) {
           System.out.println("tem açucar"+ Acucar);
        }else{
            System.out.println("Nao tem açucar");
        }
        System.out.println("-------------");
        }
    }


