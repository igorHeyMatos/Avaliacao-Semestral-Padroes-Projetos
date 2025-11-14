public class Cliente {

    private String nome;
    private int idade;
    private double patrimonio;

    public Cliente(String nome, int idade, double patrimonio) {
        this.nome = nome;
        this.idade = idade;
        this.patrimonio = patrimonio;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPatrimonio() {
        return patrimonio;
    }
}
