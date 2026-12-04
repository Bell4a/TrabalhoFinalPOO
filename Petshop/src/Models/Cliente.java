package Models;

public class Cliente extends Pessoa {

    // Variáveis
    private String email;

    // Construtor
    public Cliente(int id, String nome, String cpf,
            String telefone, String email) {

        super(id, nome, cpf, telefone);
        this.email = email;
    }

    // No mínimo 1 sobrecarga/sobrescrita de método
    // Sobreescrita do método
    @Override
    public String getTipo() {
        return "Cliente";
    }

    public String getEmail() {
        return email;
    }

    // Sobreescrita do método
    // Compara dois clientes pelo ID
    @Override
    public boolean equals(Object obj) { // equals

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Cliente outro = (Cliente) obj;

        return getId() == outro.getId();
    }
}
