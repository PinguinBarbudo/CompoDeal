package fahen.com.controller;

import java.util.List;
import java.util.stream.Collectors;

import fahen.com.dao.ProdutoDAO;
import fahen.com.dao.impl.ProdutoDAOImpl;
import fahen.com.model.Produto;
import fahen.com.service.ProdutoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProdutoController {

    @FXML private TextField txtProduto;
    @FXML private TextField txtDescricao;
    @FXML private TextField txtTipo;
    @FXML private TextField txtTamanhoPeso;
    @FXML private TextField txtQuantidadeDisponivel;
    @FXML private TextField txtCustoExtra;
    @FXML private TextField txtCustoInsumo;
    @FXML private TextField txtValorUnitario;
    @FXML private TextField txtValorVenda;
    @FXML private TextField txtLucro;
    @FXML private TextField txtStatus;
    @FXML private TextField txtImgPrincipal;
    @FXML private TextField txtFiltro;

    @FXML private Button btnSalvar;
    @FXML private Button btnNovo;
    @FXML private Button btnExcluir;
    @FXML private Button btnPesquisar;
    @FXML private Button btnLimparFiltro;

    @FXML private TableView<Produto> tabelaProdutos;
    @FXML private TableColumn<Produto, Integer> colId;
    @FXML private TableColumn<Produto, String> colProduto;
    @FXML private TableColumn<Produto, String> colTipo;
    @FXML private TableColumn<Produto, Integer> colEstoque;
    @FXML private TableColumn<Produto, Double> colValorVenda;
    @FXML private TableColumn<Produto, Double> colCustoInsumo;
    @FXML private TableColumn<Produto, Double> colLucro;
    @FXML private TableColumn<Produto, String> colStatus;

    private ProdutoService produtoService;
    private ObservableList<Produto> produtosList;
    private ObservableList<Produto> produtosFiltrados;

    private Produto produtoSelecionado;
    private boolean editando = false;

    public ProdutoController() {
        ProdutoDAO produtoDAO = new ProdutoDAOImpl();
        this.produtoService = new ProdutoService(produtoDAO);
    }

    @FXML
    private void initialize() {
        // Configura as colunas da tabela
        configurarTabela();
        
        // Carrega os produtos
        carregarProdutos();
        
        // Configura listeners
        configurarListeners();
        
        // Estado inicial
        novoProduto();
        
        // Configurar cálculos automáticos
        configurarCalculos();
    }

    private void configurarTabela() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idProduto"));
        colProduto.setCellValueFactory(new PropertyValueFactory<>("produto"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colEstoque.setCellValueFactory(new PropertyValueFactory<>("quantidadeDisponivel"));
        colValorVenda.setCellValueFactory(new PropertyValueFactory<>("valorVenda"));
        colCustoInsumo.setCellValueFactory(new PropertyValueFactory<>("custoInsumo"));
        colLucro.setCellValueFactory(new PropertyValueFactory<>("lucro"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Ajusta estilo da tabela
        tabelaProdutos.setStyle("-fx-font-size: 12px;");
    }

    private void configurarListeners() {
        // Listener para seleção na tabela
        tabelaProdutos.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> selecionarProduto(newValue)
        );

        // Listener para filtro em tempo real
        txtFiltro.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.isEmpty()) {
                filtrarProdutos();
            }
        });
    }

    private void configurarCalculos() {
        // Listener para calcular lucro automaticamente
        txtValorVenda.textProperty().addListener((observable, oldValue, newValue) -> {
            calcularLucro();
        });
        
        txtCustoInsumo.textProperty().addListener((observable, oldValue, newValue) -> {
            calcularLucro();
        });
        
        txtCustoExtra.textProperty().addListener((observable, oldValue, newValue) -> {
            calcularLucro();
        });
    }

    private void calcularLucro() {
        try {
            double valorVenda = txtValorVenda.getText().isEmpty() ? 0 : Double.parseDouble(txtValorVenda.getText());
            double custoInsumo = txtCustoInsumo.getText().isEmpty() ? 0 : Double.parseDouble(txtCustoInsumo.getText());
            double custoExtra = txtCustoExtra.getText().isEmpty() ? 0 : Double.parseDouble(txtCustoExtra.getText());
            
            double custoTotal = custoInsumo + custoExtra;
            double lucro = valorVenda - custoTotal;
            
            txtLucro.setText(String.format("%.2f", lucro));
        } catch (NumberFormatException e) {
            // Ignora erros de parse durante a digitação
        }
    }

    private void carregarProdutos() {
        try {
            List<Produto> produtos = produtoService.listar();
            produtosList = FXCollections.observableArrayList(produtos);
            produtosFiltrados = FXCollections.observableArrayList(produtosList);
            tabelaProdutos.setItems(produtosFiltrados);
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao carregar produtos: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void salvarProduto() {
        if (validarCampos()) {
            try {
                Produto produto;
                if (editando && produtoSelecionado != null) {
                    produto = produtoSelecionado;
                } else {
                    produto = new Produto();
                }

                // Preenche os dados do produto
                produto.setProduto(txtProduto.getText().trim());
                produto.setDescricao(txtDescricao.getText().trim());
                produto.setTipo(txtTipo.getText().trim());
                produto.setStatus(txtStatus.getText().trim());
                produto.setImgPrincipal(txtImgPrincipal.getText().trim());

                // Campos numéricos
                produto.setTamanhoPeso(txtTamanhoPeso.getText().isEmpty() ? 0.0 : Double.parseDouble(txtTamanhoPeso.getText()));
                produto.setQuantidadeDisponivel(txtQuantidadeDisponivel.getText().isEmpty() ? 0 : Integer.parseInt(txtQuantidadeDisponivel.getText()));
                produto.setCustoExtra(txtCustoExtra.getText().isEmpty() ? 0.0 : Double.parseDouble(txtCustoExtra.getText()));
                produto.setCustoInsumo(txtCustoInsumo.getText().isEmpty() ? 0.0 : Double.parseDouble(txtCustoInsumo.getText()));
                produto.setValorUnitario(txtValorUnitario.getText().isEmpty() ? 0.0 : Double.parseDouble(txtValorUnitario.getText()));
                produto.setValorVenda(txtValorVenda.getText().isEmpty() ? 0.0 : Double.parseDouble(txtValorVenda.getText()));
                produto.setLucro(txtLucro.getText().isEmpty() ? 0.0 : Double.parseDouble(txtLucro.getText()));

                produtoService.salvar(produto);

                mostrarAlerta("Sucesso", 
                    editando ? "Produto atualizado com sucesso!" : "Produto cadastrado com sucesso!", 
                    Alert.AlertType.INFORMATION);

                limparCampos();
                carregarProdutos();
                
            } catch (NumberFormatException e) {
                mostrarAlerta("Erro", "Por favor, insira valores numéricos válidos nos campos de preço e quantidade.", Alert.AlertType.ERROR);
            } catch (Exception e) {
                mostrarAlerta("Erro", "Erro ao salvar produto: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void novoProduto() {
        editando = false;
        produtoSelecionado = null;
        limparCampos();
        btnSalvar.setText("Salvar");
        btnExcluir.setDisable(true);
        tabelaProdutos.getSelectionModel().clearSelection();
        
        // Valores padrão
        txtStatus.setText("Ativo");
        txtQuantidadeDisponivel.setText("0");
        txtCustoInsumo.setText("0.00");
        txtCustoExtra.setText("0.00");
        txtValorUnitario.setText("0.00");
        txtValorVenda.setText("0.00");
        txtLucro.setText("0.00");
    }

    @FXML
    private void excluirProduto() {
        if (produtoSelecionado != null) {
            try {
                produtoService.excluir(produtoSelecionado.getIdProduto());
                mostrarAlerta("Sucesso", "Produto excluído com sucesso!", Alert.AlertType.INFORMATION);
                limparCampos();
                carregarProdutos();
            } catch (Exception e) {
                mostrarAlerta("Erro", "Erro ao excluir produto: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        } else {
            mostrarAlerta("Aviso", "Nenhum produto selecionado para excluir.", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void pesquisarProdutos() {
        filtrarProdutos();
    }

    @FXML
    private void limparFiltro() {
        txtFiltro.clear();
        filtrarProdutos();
    }

    private void filtrarProdutos() {
        String filtro = txtFiltro.getText().toLowerCase();
        if (filtro.isEmpty()) {
            produtosFiltrados.setAll(produtosList);
        } else {
            List<Produto> filtrado = produtosList.stream()
                .filter(produto -> produto.getProduto().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
            produtosFiltrados.setAll(filtrado);
        }
    }

    private void selecionarProduto(Produto produto) {
        if (produto != null) {
            this.produtoSelecionado = produto;
            this.editando = true;
            
            // Preenche os campos do formulário
            txtProduto.setText(produto.getProduto());
            txtDescricao.setText(produto.getDescricao());
            txtTipo.setText(produto.getTipo());
            txtTamanhoPeso.setText(produto.getTamanhoPeso() != null ? produto.getTamanhoPeso().toString() : "");
            txtQuantidadeDisponivel.setText(produto.getQuantidadeDisponivel() != null ? produto.getQuantidadeDisponivel().toString() : "");
            txtCustoExtra.setText(produto.getCustoExtra() != null ? String.format("%.2f", produto.getCustoExtra()) : "");
            txtCustoInsumo.setText(produto.getCustoInsumo() != null ? String.format("%.2f", produto.getCustoInsumo()) : "");
            txtValorUnitario.setText(produto.getValorUnitario() != null ? String.format("%.2f", produto.getValorUnitario()) : "");
            txtValorVenda.setText(produto.getValorVenda() != null ? String.format("%.2f", produto.getValorVenda()) : "");
            txtLucro.setText(produto.getLucro() != null ? String.format("%.2f", produto.getLucro()) : "");
            txtStatus.setText(produto.getStatus());
            txtImgPrincipal.setText(produto.getImgPrincipal() != null ? produto.getImgPrincipal() : "");

            btnSalvar.setText("Atualizar");
            btnExcluir.setDisable(false);
        }
    }

    private void limparCampos() {
        txtProduto.clear();
        txtDescricao.clear();
        txtTipo.clear();
        txtTamanhoPeso.clear();
        txtQuantidadeDisponivel.clear();
        txtCustoExtra.clear();
        txtCustoInsumo.clear();
        txtValorUnitario.clear();
        txtValorVenda.clear();
        txtLucro.clear();
        txtStatus.clear();
        txtImgPrincipal.clear();
        
        editando = false;
        produtoSelecionado = null;
        btnSalvar.setText("Salvar");
        btnExcluir.setDisable(true);
    }

    private boolean validarCampos() {
        if (txtProduto.getText().trim().isEmpty()) {
            mostrarAlerta("Validação", "O campo Nome do Produto é obrigatório.", Alert.AlertType.WARNING);
            txtProduto.requestFocus();
            return false;
        }
        
        if (txtTipo.getText().trim().isEmpty()) {
            mostrarAlerta("Validação", "O campo Tipo é obrigatório.", Alert.AlertType.WARNING);
            txtTipo.requestFocus();
            return false;
        }
        
        if (txtStatus.getText().trim().isEmpty()) {
            mostrarAlerta("Validação", "O campo Status é obrigatório.", Alert.AlertType.WARNING);
            txtStatus.requestFocus();
            return false;
        }
        
        // Validação de campos numéricos
        try {
            if (!txtQuantidadeDisponivel.getText().isEmpty()) {
                Integer.parseInt(txtQuantidadeDisponivel.getText());
            }
            if (!txtValorVenda.getText().isEmpty()) {
                Double.parseDouble(txtValorVenda.getText());
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Validação", "Por favor, insira valores numéricos válidos.", Alert.AlertType.WARNING);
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