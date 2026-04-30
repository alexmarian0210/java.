public class Pessoa {
    private String nome, email;
    private int  idade;
    
    //construtor 1
    public Pessoa(String nome) {
        this.nome = nome;
    }

    public Pessoa(String nome, String email, int idade){
        this.nome = nome;
        this.email = email;
        this.idade = idade;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "nome: "+ nome+ "| idade: " +idade+ "|email "+email;
    }
}