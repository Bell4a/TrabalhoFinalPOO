package Tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Exceptions.PetShopException;
import Models.Cliente;
import Repository.PetShopRepository;

public class PetShopRepositoryTest { // No mínimo 2 classes de teste unitário

    @BeforeEach
    void limparListasAntesDeCadaTeste() {
        PetShopRepository.clientes.clear();
        PetShopRepository.funcionarios.clear();
        PetShopRepository.animais.clear();
        PetShopRepository.servicos.clear();
        PetShopRepository.agendamentos.clear();
    }

    @Test
    void deveLerArquivoCsvEPopularListas() {
        PetShopRepository.lerCSV();

        assertFalse(PetShopRepository.clientes.isEmpty(), "A lista de clientes não deveria estar vazia após lerCSV()");
        assertTrue(
            !PetShopRepository.animais.isEmpty() || !PetShopRepository.servicos.isEmpty(),
            "Outras entidades deveriam ser carregadas do CSV"
        );
    }

    @Test
    void deveBuscarClienteExistenteERetornarNuloParaInexistente() {
        PetShopRepository.lerCSV();

        Cliente encontrado = PetShopRepository.buscarCliente(1);
        Cliente inexistente = PetShopRepository.buscarCliente(999);

        assertNotNull(encontrado);
        assertEquals(1, encontrado.getId());
        assertNull(inexistente);
    }

    @Test
    void deveLancarExcecaoAoCadastrarClienteComIdDuplicado() throws PetShopException {
        Cliente original = new Cliente(10, "Carla", "11122233344", "47999990000", "carla@email.com");
        Cliente duplicado = new Cliente(10, "Carla Duplicada", "99988877766", "47988880000", "duplicado@email.com");

        PetShopRepository.cadastrarCliente(original);

        assertThrows(PetShopException.class, () -> PetShopRepository.cadastrarCliente(duplicado));
    }
}