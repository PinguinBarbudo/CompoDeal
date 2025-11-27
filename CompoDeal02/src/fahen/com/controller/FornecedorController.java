package fahen.com.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import fahen.com.dao.FornecedorDAO;
import fahen.com.dao.impl.FornecedorDAOImpl;
import fahen.com.model.Fornecedor;
import fahen.com.service.FornecedorService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class FornecedorController {

    @FXML private TextField txtFornecedor;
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

    @FXML private TableView<Fornecedor> tabelaFornecedores;
    @FXML private TableColumn<Fornecedor, Integer> colId;
    @FXML private TableColumn<Fornecedor, String> colFornecedor;
    @FXML private TableColumn<Fornecedor, String> colTelefone;
    @FXML private TableColumn<Fornecedor, String> colEmail;
    @FXML private TableColumn<Fornecedor, String> colEndereco;
    @FXML private TableColumn<Fornecedor, String> colDataCadastro;

    private FornecedorService fornecedorService;
    private ObservableList<Fornecedor> fornecedoresList;
    private ObservableList<Fornecedor> fornecedoresFiltrados;

    private Fornecedor fornecedorSelecionado;
    private boolean editando = false;

    public FornecedorController() {
        FornecedorDAO fornecedorDAO = new FornecedorDAOImpl();
        this.fornecedorService = new FornecedorService(fornecedorDAO);
    }

    @FXML
    private void initialize() {
        // Configura as colunas da tabela
        configurarTabela();
        
        // Carrega os fornecedores
        carregarFornecedores();
        
        // Configura listeners
        configurarListeners();
        
        // Estado inicial
        novoFornecedor();
    }

    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFornecedor.setCellValueFactory(new PropertyValueFactory<>("fornecedor"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));
        colDataCadastro.setCellValueFactory(new PropertyValueFactory<>("dataCadastro"));

        // Ajusta estilo da tabela
        tabelaFornecedores.setStyle("-fx-font-size: 12px;");
    }

    private void configurarListeners() {
        // Listener para seleção na tabela
        tabelaFornecedores.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> selecionarFornecedor(newValue)
        );

        // Listener para filtro em tempo real
        txtFiltro.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.isEmpty()) {
                filtrarFornecedores();
            }
        });
    }

    private void carregarFornecedores() {
        try {
            List<Fornecedor> fornecedores = fornecedorService.listar();
            fornecedoresList = FXCollections.observableArrayList(fornecedores);
            fornecedoresFiltrados = FXCollections.observableArrayList(fornecedoresList);
            tabelaFornecedores.setItems(fornecedoresFiltrados);
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao carregar fornecedores: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void salvarFornecedor() {
        if (validarCampos()) {
            try {
                Fornecedor fornecedor;
                if (editando && fornecedorSelecionado != null) {
                    fornecedor = fornecedorSelecionado;
                } else {
                    fornecedor = new Fornecedor();
                }

                // Preenche os dados do fornecedor
                fornecedor.setFornecedor(txtFornecedor.getText().trim());
                fornecedor.setTelefone(txtTelefone.getText().trim());
                fornecedor.setEmail(txtEmail.getText().trim());
                fornecedor.setEndereco(txtEndereco.getText().trim());
                fornecedor.setDataCadastro(txtDataCadastro.getText().trim());

                fornecedorService.salvar(fornecedor);

                mostrarAlerta("Sucesso", 
                    editando ? "Fornecedor atualizado com sucesso!" : "Fornecedor cadastrado com sucesso!", 
                    Alert.AlertType.INFORMATION);

                limparCampos();
                carregarFornecedores();
                
            } catch (Exception e) {
                mostrarAlerta("Erro", "Erro ao salvar fornecedor: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void novoFornecedor() {
        editando = false;
        fornecedorSelecionado = null;
        limparCampos();
        btnSalvar.setText("Salvar");
        btnExcluir.setDisable(true);
        tabelaFornecedores.getSelectionModel().clearSelection();
        
        // Data atual como padrão
        txtDataCadastro.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }

    @FXML
    private void excluirFornecedor() {
        if (fornecedorSelecionado != null) {
            try {
                fornecedorService.excluir(fornecedorSelecionado.getId());
                mostrarAlerta("Sucesso", "Fornecedor excluído com sucesso!", Alert.AlertType.INFORMATION);
                limparCampos();
                carregarFornecedores();
            } catch (Exception e) {
                mostrarAlerta("Erro", "Erro ao excluir fornecedor: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        } else {
            mostrarAlerta("Aviso", "Nenhum fornecedor selecionado para excluir.", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void pesquisarFornecedores() {
        filtrarFornecedores();
    }

    @FXML
    private void limparFiltro() {
        txtFiltro.clear();
        filtrarFornecedores();
    }

    private void filtrarFornecedores() {
        String filtro = txtFiltro.getText().toLowerCase();
        if (filtro.isEmpty()) {
            fornecedoresFiltrados.setAll(fornecedoresList);
        } else {
            List<Fornecedor> filtrado = fornecedoresList.stream()
                .filter(fornecedor -> fornecedor.getFornecedor().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
            fornecedoresFiltrados.setAll(filtrado);
        }
    }

    private void selecionarFornecedor(Fornecedor fornecedor) {
        if (fornecedor != null) {
            this.fornecedorSelecionado = fornecedor;
            this.editando = true;
            
            // Preenche os campos do formulário
            txtFornecedor.setText(fornecedor.getFornecedor());
            txtTelefone.setText(fornecedor.getTelefone());
            txtEmail.setText(fornecedor.getEmail());
            txtEndereco.setText(fornecedor.getEndereco());
            txtDataCadastro.setText(fornecedor.getDataCadastro());

            btnSalvar.setText("Atualizar");
            btnExcluir.setDisable(false);
        }
    }

    private void limparCampos() {
        txtFornecedor.clear();
        txtTelefone.clear();
        txtEmail.clear();
        txtEndereco.clear();
        txtDataCadastro.clear();
        
        editando = false;
        fornecedorSelecionado = null;
        btnSalvar.setText("Salvar");
        btnExcluir.setDisable(true);
    }

    private boolean validarCampos() {
        if (txtFornecedor.getText().trim().isEmpty()) {
            mostrarAlerta("Validação", "O campo Nome do Fornecedor é obrigatório.", Alert.AlertType.WARNING);
            txtFornecedor.requestFocus();
            return false;
        }
        
        if (txtTelefone.getText().trim().isEmpty()) {
            mostrarAlerta("Validação", "O campo Telefone é obrigatório.", Alert.AlertType.WARNING);
            txtTelefone.requestFocus();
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