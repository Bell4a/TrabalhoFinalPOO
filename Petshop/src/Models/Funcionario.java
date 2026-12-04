package Models;

public class Funcionario extends Pessoa {
    // Variáveis
    private String cargo;

    // Construtor
    public Funcionario(int id, String nome, String cpf,
            String telefone, String cargo) {

        super(id, nome, cpf, telefone);
        this.cargo = cargo;
    }

    // Sobreescrita do método
    @Override
    public String getTipo() {
        return "Funcionario";
    }

    public String getCargo() {
        return cargo;
    }

    // Método equals
    // Compara dois funcionários pelo ID
    @Override
    public boolean equals(Object obj) { //equals

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Funcionario outro = (Funcionario) obj;

        return getId() == outro.getId();
    }
}
