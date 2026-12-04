// Interface grafica usando window builder

package View; 

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import Exceptions.PetShopException;
import Models.Cliente;
import Repository.PetShopRepository;

public class PetShopWindow {

    private JFrame frame;
    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtBuscaId;
    private JLabel lblResumo;
    private JTable tableClientes;
    private DefaultTableModel tableModel;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    PetShopWindow window = new PetShopWindow();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public PetShopWindow() {
        initialize();
        carregarCsv();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("PetShop - Clientes, CSV e BIN");
        frame.setBounds(100, 100, 860, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(new BorderLayout(10, 10));
        frame.setContentPane(contentPane);

        // Topo: formulário de cadastro + resumo das listas carregadas
        JPanel panelTopo = new JPanel(new BorderLayout(5, 8));
        contentPane.add(panelTopo, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridLayout(5, 2, 6, 6));
        panelTopo.add(panelForm, BorderLayout.CENTER);

        panelForm.add(new JLabel("ID:"));
        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        panelForm.add(txtNome);

        panelForm.add(new JLabel("CPF:"));
        txtCpf = new JTextField();
        panelForm.add(txtCpf);

        panelForm.add(new JLabel("Telefone:"));
        txtTelefone = new JTextField();
        panelForm.add(txtTelefone);

        panelForm.add(new JLabel("E-mail:"));
        txtEmail = new JTextField();
        panelForm.add(txtEmail);

        lblResumo = new JLabel("Registros carregados: ");
        panelTopo.add(lblResumo, BorderLayout.SOUTH);

        // Centro: tabela de clientes
        tableModel = new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Nome", "CPF", "Telefone", "E-mail" }
        );
        tableClientes = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableClientes);
        contentPane.add(scrollPane, BorderLayout.CENTER);

        // Rodapé: ações de cadastro, CSV, BIN e busca por ID
        JPanel panelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        contentPane.add(panelAcoes, BorderLayout.SOUTH);

        JButton btnCadastrar = new JButton("Cadastrar Cliente");
        btnCadastrar.addActionListener(e -> cadastrarCliente());
        panelAcoes.add(btnCadastrar);

        JButton btnCsv = new JButton("Ler CSV");
        btnCsv.addActionListener(e -> carregarCsv());
        panelAcoes.add(btnCsv);

        JButton btnExportarBin = new JButton("Exportar BIN");
        btnExportarBin.addActionListener(e -> exportarBin());
        panelAcoes.add(btnExportarBin);

        JButton btnImportarBin = new JButton("Importar BIN");
        btnImportarBin.addActionListener(e -> importarBin());
        panelAcoes.add(btnImportarBin);

        panelAcoes.add(new JLabel("Buscar ID:"));
        txtBuscaId = new JTextField(6);
        panelAcoes.add(txtBuscaId);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscarCliente());
        panelAcoes.add(btnBuscar);
    }

    private void limparListas() {
        PetShopRepository.clientes.clear();
        PetShopRepository.funcionarios.clear();
        PetShopRepository.animais.clear();
        PetShopRepository.servicos.clear();
        PetShopRepository.agendamentos.clear();
    }

    private void carregarCsv() {
        limparListas();
        PetShopRepository.lerCSV();
        atualizarTela();
    }

    private void exportarBin() {
        PetShopRepository.exportarBIN();
        JOptionPane.showMessageDialog(frame, "Dados exportados para src/Dados/petshop.bin!");
    }

    private void importarBin() {
        limparListas();
        PetShopRepository.importarBIN();
        atualizarTela();
        JOptionPane.showMessageDialog(frame, "Dados importados de src/Dados/petshop.bin!");
    }

    private void cadastrarCliente() {
        try { // try/catch
            int id = Integer.parseInt(txtId.getText().trim());
            String nome = txtNome.getText().trim();
            String cpf = txtCpf.getText().trim();
            String telefone = txtTelefone.getText().trim();
            String email = txtEmail.getText().trim();

            Cliente cliente = new Cliente(id, nome, cpf, telefone, email);
            PetShopRepository.cadastrarCliente(cliente);
            atualizarTela();
            limparCampos();

            JOptionPane.showMessageDialog(frame, "Cliente cadastrado com sucesso!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Digite um ID numérico válido.", "Erro", JOptionPane.ERROR_MESSAGE);
        } catch (PetShopException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Erro de Cadastro", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buscarCliente() {
        try { // try/catch
            int id = Integer.parseInt(txtBuscaId.getText().trim());
            Cliente encontrado = PetShopRepository.buscarCliente(id);

            if (encontrado != null) {
                JOptionPane.showMessageDialog(
                    frame,
                    "ID: " + encontrado.getId()
                        + "\nNome: " + encontrado.getNome()
                        + "\nE-mail: " + encontrado.getEmail()
                );
            } else {
                JOptionPane.showMessageDialog(frame, "Cliente não encontrado para o ID " + id + ".");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Informe um ID numérico válido para buscar.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarTela() {
        tableModel.setRowCount(0);
        for (Cliente c : PetShopRepository.clientes) {
            tableModel.addRow(new Object[] {
                c.getId(),
                c.getNome(),
                c.getCpf(),
                c.getTelefone(),
                c.getEmail()
            });
        }

        lblResumo.setText(
            "Clientes: " + PetShopRepository.clientes.size()
            + " | Funcionários: " + PetShopRepository.funcionarios.size()
            + " | Animais: " + PetShopRepository.animais.size()
            + " | Serviços: " + PetShopRepository.servicos.size()
            + " | Agendamentos: " + PetShopRepository.agendamentos.size()
        );
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
    }
}