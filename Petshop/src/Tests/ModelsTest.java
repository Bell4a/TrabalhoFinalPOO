package Tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import Models.Agendamento;
import Models.Animal;
import Models.Cliente;
import Models.Funcionario;
import Models.Pessoa;
import Models.Servico;

public class ModelsTest { // No mínimo 2 classes de teste unitário

    @Test
    void deveCriarClienteEFuncionarioComTiposCorretos() {
        Pessoa cliente = new Cliente(1, "Maria", "123", "4799999", "maria@email.com");
        Pessoa funcionario = new Funcionario(1, "Pedro", "123", "4799999", "Tosador");

        assertEquals("Cliente", cliente.getTipo());
        assertEquals("Funcionario", funcionario.getTipo());
        assertEquals("Maria", cliente.getNome());
        assertEquals("Tosador", ((Funcionario) funcionario).getCargo());
    }

    @Test
    void deveCompararEntidadesPorIdNoEquals() {
        Cliente c1 = new Cliente(1, "Maria", "123", "4799999", "maria@email.com");
        Cliente c2 = new Cliente(1, "Joao", "456", "4788888", "joao@email.com");
        Cliente c3 = new Cliente(2, "Ana", "789", "4777777", "ana@email.com");

        assertEquals(c1, c2);
        assertNotEquals(c1, c3);

        Servico s1 = new Servico(1, "Banho", 45.0);
        Servico s2 = new Servico(2, "Tosa", 60.0);
        assertNotEquals(s1, s2);
    }

    @Test
    void deveCriarAnimalEServicoEAgendamento() {
        Animal animal = new Animal(1, "Bob", "Cachorro", "Labrador", 3, 1);
        Servico servico = new Servico(1, "Banho", 45.0);
        Agendamento agendamento = new Agendamento(1, animal.getId(), 1, servico.getId(), "10/12/2026", "14:00");

        assertEquals("Bob", animal.getNome());
        assertEquals(45.0, servico.getValor());
        assertEquals("14:00", agendamento.getHorario());
    }
}