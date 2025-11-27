package fahen.com.controller;

import java.util.List;
import java.util.stream.Collectors;

import fahen.com.dao.ClienteDAO;
import fahen.com.dao.impl.ClienteDAOImpl;
import fahen.com.model.Cliente;
import fahen.com.service.ClienteService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClienteController {

    @FXML private TextField txtNome;
    @FXML private TextField txtTelefone;
    @FXML private TextField txtEmail;
    @FXML private TextField txtEndereco;
    @FXML private TextField txtDataCadastro;
    @FXML private TextField txtFiltro;

    @FXML private Button btnSalvar;
    @FXML private Button btnNovo;
    @FXML private Button btnExcluir;
    @FXML private Button btnPesquisar;
    @FXML private Button btnLimparFiltro;

    @FXML private TableView<Cliente> tabelaClientes;
    @FXML private TableColumn<Cliente, Integer> colId;
    @FXML private TableColumn<Cliente, String> colNome;
    @FXML private TableColumn<Cliente, String> colTelefone;
    @FXML private TableColumn<Cliente, String> colEmail;
    @FXML private TableColumn<Cliente, String> colEndereco;
    @FXML private TableColumn<Cliente, String> colDataCadastro;

    private ClienteService clienteService;
    private ObservableList<Cliente> clientesList;
    private ObservableList<Cliente> clientesFiltrados;

    private Cliente clienteSelecionado;
    private boolean editando = false;

    public ClienteController() {
        ClienteDAO clienteDAO = new ClienteDAOImpl();
        this.clienteService = new ClienteService(clienteDAO);
    }

    @FXML
    private void initialize() {
        // Configura as colunas da tabela
        configurarTabela();
        
        // Carrega os clientes
        carregarClientes();
        
        // Configura listeners
        configurarListeners();
        
        // Estado inicial
        novoCliente();
    }

    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idCliente"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));
        colDataCadastro.setCellValueFactory(new PropertyValueFactory<>("dataCadastro"));

        // Ajusta estilo da tabela
        tabelaClientes.setStyle("-fx-font-size: 12px;");
    }

    private void configurarListeners() {
        // Listener para seleção na tabela
        tabelaClientes.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> selecionarCliente(newValue)
        );

        // Listener para filtro em tempo real
        txtFiltro.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.isEmpty()) {
                filtrarClientes();
            }
        });
    }

    private void carregarClientes() {
        try {
            List<Cliente> clientes = clienteService.listar();
            clientesList = FXCollections.observableArrayList(clientes);
            clientesFiltrados = FXCollections.observableArrayList(clientesList);
            tabelaClientes.setItems(clientesFiltrados);
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao carregar clientes: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void salvarCliente() {
        if (validarCampos()) {
            try {
                Cliente cliente;
                if (editando && clienteSelecionado != null) {
                    cliente = clienteSelecionado;
                } else {
                    cliente = new Cliente();
                }

                cliente.setCliente(txtNome.getText().trim());
                cliente.setTelefone(txtTelefone.getText().trim());
                cliente.setEmail(txtEmail.getText().trim());
                cliente.setEndereco(txtEndereco.getText().trim());
                cliente.setDataCadastro(txtDataCadastro.getText().trim());

                clienteService.salvar(cliente);

                mostrarAlerta("Sucesso", 
                    editando ? "Cliente atualizado com sucesso!" : "Cliente cadastrado com sucesso!", 
                    Alert.AlertType.INFORMATION);

                limparCampos();
                carregarClientes();
                
            } catch (Exception e) {
                mostrarAlerta("Erro", "Erro ao salvar cliente: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void novoCliente() {
        editando = false;
        clienteSelecionado = null;
        limparCampos();
        btnSalvar.setText("Salvar");
        btnExcluir.setDisable(true);
        tabelaClientes.getSelectionModel().clearSelection();
    }

    @FXML
    private void excluirCliente() {
        if (clienteSelecionado != null) {
            try {
                clienteService.excluir(clienteSelecionado.getIdCliente());
                mostrarAlerta("Sucesso", "Cliente excluído com sucesso!", Alert.AlertType.INFORMATION);
                limparCampos();
                carregarClientes();
            } catch (Exception e) {
                mostrarAlerta("Erro", "Erro ao excluir cliente: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        } else {
            mostrarAlerta("Aviso", "Nenhum cliente selecionado para excluir.", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void pesquisarClientes() {
        filtrarClientes();
    }

    @FXML
    private void limparFiltro() {
        txtFiltro.clear();
        filtrarClientes();
    }

    private void filtrarClientes() {
        String filtro = txtFiltro.getText().toLowerCase();
        if (filtro.isEmpty()) {
            clientesFiltrados.setAll(clientesList);
        } else {
            List<Cliente> filtrado = clientesList.stream()
                .filter(cliente -> cliente.getCliente().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
            clientesFiltrados.setAll(filtrado);
        }
    }

    private void selecionarCliente(Cliente cliente) {
        if (cliente != null) {
            this.clienteSelecionado = cliente;
            this.editando = true;
            
            txtNome.setText(cliente.getCliente());
            txtTelefone.setText(cliente.getTelefone());
            txtEmail.setText(cliente.getEmail());
            txtEndereco.setText(cliente.getEndereco());
            txtDataCadastro.setText(cliente.getDataCadastro());

            btnSalvar.setText("Atualizar");
            btnExcluir.setDisable(false);
        }
    }

    private void limparCampos() {
        txtNome.clear();
        txtTelefone.clear();
        txtEmail.clear();
        txtEndereco.clear();
        txtDataCadastro.clear();
        editando = false;
        clienteSelecionado = null;
        btnSalvar.setText("Salvar");
        btnExcluir.setDisable(true);
    }

    private boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()) {
            mostrarAlerta("Validação", "O campo Nome é obrigatório.", Alert.AlertType.WARNING);
            txtNome.requestFocus();
            return false;
        }
        
        if (txtDataCadastro.getText().trim().isEmpty()) {
            mostrarAlerta("Validação", "O campo Data de Cadastro é obrigatório.", Alert.AlertType.WARNING);
            txtDataCadastro.requestFocus();
            return false;
        }
        
        return true;
    }

    private void mostrarAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}