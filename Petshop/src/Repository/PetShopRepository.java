package Repository;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import Exceptions.PetShopException;
import Models.*;

public class PetShopRepository {
    
    //No mínimo 1 tipo de collection(List)
    // Listas que vão armazenar os objetos lidos do CSV
    public static ArrayList<Cliente> clientes = new ArrayList<>();
    public static ArrayList<Funcionario> funcionarios = new ArrayList<>();
    public static ArrayList<Animal> animais = new ArrayList<>();
    public static ArrayList<Servico> servicos = new ArrayList<>();
    public static ArrayList<Agendamento> agendamentos = new ArrayList<>();

    // Método responsável por ler o arquivo CSV
    public static void lerCSV() {

        String caminho = "src/Dados/petshop.csv";

        try { // try/catch

            BufferedReader br = new BufferedReader(new FileReader(caminho));

            String linha;

            // Pula o cabeçalho do arquivo
            br.readLine();

            // Lê o arquivo linha por linha
            while ((linha = br.readLine()) != null) {

                // Separa os dados usando o ponto e vírgula
                String[] dados = linha.split(";", -1);

                // Identifica o tipo de cadastro
                String tipo = dados[0];

                if (tipo.equals("CLIENTE")) {

                    Cliente cliente = new Cliente(
                            Integer.parseInt(dados[1]),
                            dados[2],
                            dados[3],
                            dados[4],
                            dados[5]);

                    // Adiciona o cliente na lista
                    clientes.add(cliente);

                } else if (tipo.equals("FUNCIONARIO")) {

                    Funcionario funcionario = new Funcionario(
                            Integer.parseInt(dados[1]),
                            dados[2],
                            dados[3],
                            dados[4],
                            dados[6]);

                    // Adiciona o funcionário na lista
                    funcionarios.add(funcionario);

                } else if (tipo.equals("ANIMAL")) {

                    Animal animal = new Animal(
                            Integer.parseInt(dados[1]),
                            dados[2],
                            dados[7],
                            dados[8],
                            Integer.parseInt(dados[9]),
                            Integer.parseInt(dados[10]));

                    // Adiciona o animal na lista
                    animais.add(animal);

                } else if (tipo.equals("SERVICO")) {

                    Servico servico = new Servico(
                            Integer.parseInt(dados[1]),
                            dados[2],
                            Double.parseDouble(dados[14]));

                    // Adiciona o serviço na lista
                    servicos.add(servico);

                } else if (tipo.equals("AGENDAMENTO")) {

                    Agendamento agendamento = new Agendamento(
                            Integer.parseInt(dados[1]),
                            Integer.parseInt(dados[11]),
                            Integer.parseInt(dados[12]),
                            Integer.parseInt(dados[13]),
                            dados[15],
                            dados[16]);

                    // Adiciona o agendamento na lista
                    agendamentos.add(agendamento);
                }
            }

            // Fecha o arquivo
            br.close();

            System.out.println("Leitura concluída!");

        } catch (Exception e) {

            System.out.println("Erro ao ler CSV: " + e.getMessage());
        }
    }

    // Método para exportar os dados para um arquivo BIN
    public static void exportarBIN() {

        try { // try/catch
            // Cria o arquivo binário
            // Deverá existir a opção para exportar as classes através do ObjectOutputStream
            ObjectOutputStream arquivo = new ObjectOutputStream(
                    new FileOutputStream("src/Dados/petshop.bin"));

            // Salva todas as listas no arquivo
            arquivo.writeObject(clientes);
            arquivo.writeObject(funcionarios);
            arquivo.writeObject(animais);
            arquivo.writeObject(servicos);
            arquivo.writeObject(agendamentos);

            arquivo.close();

            System.out.println("Dados exportados com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao exportar: " + e.getMessage());
        }
    }

    // Método para importar os dados do arquivo BIN
    public static void importarBIN() {

        try { // try/catch
            // Abre o arquivo binário
            // Deverá existir a opção de importar a "base" toda através do ObjectInputStream
            ObjectInputStream arquivo = new ObjectInputStream(
                    new FileInputStream("src/Dados/petshop.bin"));

            // Recupera cada lista do arquivo
            clientes = (ArrayList<Cliente>) arquivo.readObject();
            funcionarios = (ArrayList<Funcionario>) arquivo.readObject();
            animais = (ArrayList<Animal>) arquivo.readObject();
            servicos = (ArrayList<Servico>) arquivo.readObject();
            agendamentos = (ArrayList<Agendamento>) arquivo.readObject();

            arquivo.close();

            System.out.println("Dados importados com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro ao importar: " + e.getMessage());
        }
    }

    // Método para cadastrar um cliente
    public static void cadastrarCliente(Cliente cliente) {

        // Percorre a lista de clientes
        for (Cliente c : clientes) {

            // Verifica se já existe um cliente com o mesmo ID
            if (c.getId() == cliente.getId()) {

                // Lança a exceção personalizada
                throw new PetShopException("Já existe um cliente com esse ID!");
            }
        }

        // Adiciona o cliente se o ID não estiver cadastrado
        clientes.add(cliente);

        System.out.println("Cliente cadastrado com sucesso!");
    }

    // Método para buscar um cliente pelo ID
    public static Cliente buscarCliente(int id) {

        try { // try/catch
            // Percorre a lista de clientes
            for (Cliente c : clientes) {

                if (c.getId() == id) {
                    return c;
                }
            }

            // Se não encontrar, lança a exceção
            throw new PetShopException("Cliente não encontrado!");

        } catch (PetShopException e) {
            System.out.println("Erro na consulta: " + e.getMessage());
            return null;
        }
    }
}
