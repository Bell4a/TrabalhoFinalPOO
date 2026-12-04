import Repository.PetShopRepository;
import Exceptions.PetShopException;
import Models.*;

public class Main {
    public static void main(String[] args) {

        // Vamos fazer a leitura do arquivo petshop.csv
        System.out.println(" 1. Leitura do arquivo csv");
        PetShopRepository.lerCSV();

        // Demonstra quantos valores temos em cada lista
        System.out.println("Clientes: " + PetShopRepository.clientes.size());
        System.out.println("Funcionarios: " + PetShopRepository.funcionarios.size());
        System.out.println("Animais: " + PetShopRepository.animais.size());
        System.out.println("Servicos: " + PetShopRepository.servicos.size());
        System.out.println("Agendamentos: " + PetShopRepository.agendamentos.size());

        // Vamos exportar este arquivo para bin.
        System.out.println("\n 3. Transformando para arquivo Binário");
        PetShopRepository.exportarBIN();

        // Vamos realizar a destransformação deste arquivo bin para objetos novamente
        System.out.println("\n4. Importação do arquivo Binário");

        // Limpar as listas para demonstrar a recuperacao do arquivo
        PetShopRepository.clientes.clear();
        PetShopRepository.funcionarios.clear();
        PetShopRepository.animais.clear();
        PetShopRepository.servicos.clear();
        PetShopRepository.agendamentos.clear();

        PetShopRepository.importarBIN();

        // Mostrar novamente quantos valores temos em cada lista
        System.out.println("Clientes recuperados: " + PetShopRepository.clientes.size());
        System.out.println("Funcionarios recuperados: " + PetShopRepository.funcionarios.size());
        System.out.println("Animais recuperados: " + PetShopRepository.animais.size());
        System.out.println("Servicos recuperados: " + PetShopRepository.servicos.size());
        System.out.println("Agendamentos recuperados: " + PetShopRepository.agendamentos.size());

        // Testar os Métodos Equals
        System.out.println("\n5. Teste do Método Equals");

        Cliente cliente1 = new Cliente(1, "Maria", "123", "4799999", "maria@email.com");
        Cliente cliente2 = new Cliente(1, "Joao", "456", "4788888", "joao@email.com");

        Funcionario funcionario1 = new Funcionario(1, "Pedro", "123", "4799999", "Tosador");
        Funcionario funcionario2 = new Funcionario(2, "Lucas", "456", "4788888", "Veterinario");

        Animal animal1 = new Animal(1, "Bob", "Cachorro", "Labrador", 3, 1);
        Animal animal2 = new Animal(1, "Luna", "Gato", "Persa", 2, 2);

        Servico servico1 = new Servico(1, "Banho", 45.00);
        Servico servico2 = new Servico(2, "Tosa", 60.00);

        System.out.println("Clientes iguais: " + cliente1.equals(cliente2));
        System.out.println("Funcionarios iguais: " + funcionario1.equals(funcionario2));
        System.out.println("Animais iguais: " + animal1.equals(animal2));
        System.out.println("Servicos iguais: " + servico1.equals(servico2));

        // Testando nossa exceção personalizada
        System.out.println("\n5. Testando a Exceção Personalizada");

        try {

            // Tenta cadastrar um cliente com ID que ja existe
            Cliente novoCliente = new Cliente(
                    1, "Maria", "123", "4799999", "maria@email.com");

            PetShopRepository.cadastrarCliente(novoCliente);

        } catch (PetShopException e) {

            System.out.println("Erro: " + e.getMessage());
        }

        // Teste para buscar clientes no sistema

        System.out.println("\n6. Buscar clientes no sistema");

        Cliente clienteEncontrado = PetShopRepository.buscarCliente(1);

        if (clienteEncontrado != null) {
            System.out.println("Cliente encontrado: " + clienteEncontrado.getNome());
        }

        // Testando uma busca por ID inexistente
        PetShopRepository.buscarCliente(999);

        // Testando o Método Abstrato
        System.out.println("\n7. Tipo de Pessoa");

        System.out.println("Tipo do cliente: " + cliente1.getTipo());
        System.out.println("Tipo do funcionario: " + funcionario1.getTipo());

    }
}
