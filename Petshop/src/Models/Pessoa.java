package Models;

import java.io.Serializable;
                                        // Serializable permite que os objetos desta classe se transformem em bin.
public abstract class Pessoa implements Serializable { // Classe abstrata
    // Variáveis
    private int id;
    private String nome;
    private String cpf;
    private String telefone;

    //Construtor
    public Pessoa(int id, String nome, String cpf, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    // Getters / Setters
    public abstract String getTipo(); // No mínimo 1 método abstrato

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

}
