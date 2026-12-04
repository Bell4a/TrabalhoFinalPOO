package Models;

import java.io.Serializable;
                                // Serializable permite que os objetos desta classe se transformem em bin.
public class Servico implements Serializable {
    // Variáveis 
    private int id;
    private String nome;
    private double valor;

    //Construtor
    public Servico(int id, String nome, double valor) {
        this.id = id;
        this.nome = nome;
        this.valor = valor;
    }

    // Getters / Setters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    //Método Equals 
    // Compara dois serviços pelo ID
    @Override
    public boolean equals(Object obj) { //equals

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Servico outro = (Servico) obj;

        return getId() == outro.getId();
    }
}
