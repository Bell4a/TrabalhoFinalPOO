package Models;

import java.io.Serializable;
                                    // Serializable permite que os objetos desta classe se transformem em bin.
public class Agendamento implements Serializable {

    // Variáveis 
    private int id;
    private int idAnimal;
    private int idFuncionario;
    private int idServico;
    private String data;
    private String horario;

    // Construtor
    public Agendamento(int id, int idAnimal, int idFuncionario,
            int idServico, String data, String horario) {

        this.id = id;
        this.idAnimal = idAnimal;
        this.idFuncionario = idFuncionario;
        this.idServico = idServico;
        this.data = data;
        this.horario = horario;
    }

    // Getters / Setters
    public int getId() {
        return id;
    }

    public int getIdAnimal() {
        return idAnimal;
    }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public int getIdServico() {
        return idServico;
    }

    public String getData() {
        return data;
    }

    public String getHorario() {
        return horario;
    }
}
