package Models;

import java.io.Serializable;
                               // Serializable permite que os objetos desta classe se transformem em bin.
public class Animal implements Serializable {

    // Variáveis 
    private int id;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private int idCliente;

    // Construtor
    public Animal(int id, String nome, String especie,
            String raca, int idade, int idCliente) {

        this.id = id;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.idCliente = idCliente;
    }

    // Getters / Setters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

    public int getIdCliente() {
        return idCliente;
    }

    // Método equals
    // Compara dois animais pelo ID
    @Override
    public boolean equals(Object obj) { // equals

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Animal outro = (Animal) obj;

        return getId() == outro.getId();
    }
}
