package fahen.com.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import fahen.com.dao.ClienteDAO;
import fahen.com.dao.FormaPagamentoDAO;
import fahen.com.dao.ProdutoDAO;
import fahen.com.dao.VendaDAO;
import fahen.com.dao.impl.ClienteDAOImpl;
import fahen.com.dao.impl.FormaPagamentoDAOImpl;
import fahen.com.dao.impl.ProdutoDAOImpl;
import fahen.com.dao.impl.VendaDAOImpl;
import fahen.com.model.Cliente;
import fahen.com.model.FormaPagamento;
import fahen.com.model.Produto;
import fahen.com.model.Venda;
import fahen.com.service.VendaService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class VendaController {

    // Services e DAOs
    private VendaService vendaService;
    private ClienteDAO clienteDAO;
    private ProdutoDAO produtoDAO;
    private FormaPagamentoDAO formaPagamentoDAO;

    // Componentes FXML
    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private ComboBox<Produto> cbProduto;
    @FXML private ComboBox<String> cbStatus;
    @FXML private ComboBox<FormaPagamento> cbFormaPagamento;
    
    @FXML private TextField txtDataVenda;
    @FXML private TextField txtValorParcela;
    @FXML private TextField txtPrecoUnitario;
    @FXML private TextField txtSubtotal;
    @FXML private TextArea taObservacao;
    
    @FXML private Spinner<Integer> spnParcelas;
    @FXML private Spinner<Integer> spnQuantidade;
    
    @FXML private Button btnAdicionarProduto;
    @FXML private Button btnSalvarVenda;
    @FXML private Button btnNovaVenda;
    @FXML private Button btnCancelarVenda;
    
    @FXML private Label lblTotalItens;
    @FXML private Label lblTotalVenda;
    @FXML private Label lblFormaPagamento;
    @FXML private Label lblParcelas;
    @FXML private Label lblClienteSelecionado;
    @FXML private Label lblDataVenda;

    // Tabela de itens da venda
    @FXML private TableView<ItemVenda> tabelaItensVenda;
    @FXML private TableColumn<ItemVenda, Integer> colItemId;
    @FXML private TableColumn<ItemVenda, String> colItemProduto;
    @FXML private TableColumn<ItemVenda, Integer> colItemQuantidade;
    @FXML private TableColumn<ItemVenda, Double> colItemPrecoUnitario;
    @FXML private TableColumn<ItemVenda, Double> colItemSubtotal;
    @FXML private TableColumn<ItemVenda, String> colItemAcoes;

    // Listas e dados
    private ObservableList<ItemVenda> itensVenda;
    private ObservableList<Cliente> clientes;
    private ObservableList<Produto> produtos;
    private ObservableList<FormaPagamento> formasPagamento;
    
    private double totalVenda = 0.0;
    private int totalItens = 0;

    public VendaController() {
        VendaDAO vendaDAO = new VendaDAOImpl();
        this.vendaService = new VendaService(vendaDAO);
        this.clienteDAO = new ClienteDAOImpl();
        this.produtoDAO = new ProdutoDAOImpl();
        this.formaPagamentoDAO = new FormaPagamentoDAOImpl();
    }

    @FXML
    private void initialize() {
        // Inicializar listas
        itensVenda = FXCollections.observableArrayList();
        
        // Configurar componentes
        configurarComboboxes();
        configurarSpinners();
        configurarTabela();
        configurarListeners();
        
        // Estado inicial
        novaVenda();
        
        // Carregar dados
        carregarDados();
    }

    private void configurarComboboxes() {
        // Configurar ComboBox de status
        cbStatus.setItems(FXCollections.observableArrayList(
            "Pendente", "Confirmada", "Cancelada", "Entregue"
        ));
        
        // Configurar cell factories para mostrar nomes
        cbCliente.setCellFactory(param -> new javafx.scene.control.ListCell<Cliente>() {
            @Override
            protected void updateItem(Cliente item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getCliente());
            }
        });
        
        cbCliente.setButtonCell(new javafx.scene.control.ListCell<Cliente>() {
            @Override
            protected void updateItem(Cliente item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getCliente());
            }
        });

        cbProduto.setCellFactory(param -> new javafx.scene.control.ListCell<Produto>() {
            @Override
            protected void updateItem(Produto item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getProduto() + " - R$ " + String.format("%.2f", item.getValorVenda()));
            }
        });
        
        cbProduto.setButtonCell(new javafx.scene.control.ListCell<Produto>() {
            @Override
            protected void updateItem(Produto item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getProduto() + " - R$ " + String.format("%.2f", item.getValorVenda()));
            }
        });

        cbFormaPagamento.setCellFactory(param -> new javafx.scene.control.ListCell<FormaPagamento>() {
            @Override
            protected void updateItem(FormaPagamento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getForma());
            }
        });
        
        cbFormaPagamento.setButtonCell(new javafx.scene.control.ListCell<FormaPagamento>() {
            @Override
            protected void updateItem(FormaPagamento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getForma());
            }
        });
    }

    private void configurarSpinners() {
        // Spinner de parcelas (1-12)
        spnParcelas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 12, 1));
        
        // Spinner de quantidade (1-100)
        spnQuantidade.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
    }

    private void configurarTabela() {
        colItemId.setCellValueFactory(cellData -> 
            new SimpleIntegerProperty(cellData.getValue().getProdutoId()).asObject());
        colItemProduto.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getNomeProduto()));
        colItemQuantidade.setCellValueFactory(cellData -> 
            new SimpleIntegerProperty(cellData.getValue().getQuantidade()).asObject());
        colItemPrecoUnitario.setCellValueFactory(cellData -> 
            new SimpleDoubleProperty(cellData.getValue().getPrecoUnitario()).asObject());
        colItemSubtotal.setCellValueFactory(cellData -> 
            new SimpleDoubleProperty(cellData.getValue().getSubtotal()).asObject());
        colItemAcoes.setCellValueFactory(cellData -> 
            new SimpleStringProperty("Remover"));

        // Configurar estilo da tabela
        tabelaItensVenda.setStyle("-fx-font-size: 12px;");
        tabelaItensVenda.setItems(itensVenda);
    }

    private void configurarListeners() {
        // Listener para produto selecionado
        cbProduto.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                txtPrecoUnitario.setText(String.format("R$ %.2f", newValue.getValorVenda()));
                calcularSubtotal();
            }
        });

        // Listener para quantidade
        spnQuantidade.valueProperty().addListener((observable, oldValue, newValue) -> {
            calcularSubtotal();
        });

        // Listener para parcelas
        spnParcelas.valueProperty().addListener((observable, oldValue, newValue) -> {
            calcularParcelas();
        });

        // Listener para forma de pagamento
        cbFormaPagamento.valueProperty().addListener((observable, oldValue, newValue) -> {
            atualizarResumo();
        });

        // Listener para cliente
        cbCliente.valueProperty().addListener((observable, oldValue, newValue) -> {
            atualizarResumo();
        });
    }

    private void carregarDados() {
        try {
            // Carregar clientes
            clientes = FXCollections.observableArrayList(clienteDAO.listarTodos());
            cbCliente.setItems(clientes);

            // Carregar produtos (apenas ativos)
            List<Produto> todosProdutos = produtoDAO.listarTodos();
            List<Produto> produtosAtivos = new ArrayList<>();
            for (Produto produto : todosProdutos) {
                if ("Ativo".equalsIgnoreCase(produto.getStatus()) && 
                    produto.getQuantidadeDisponivel() > 0) {
                    produtosAtivos.add(produto);
                }
            }
            produtos = FXCollections.observableArrayList(produtosAtivos);
            cbProduto.setItems(produtos);

            // Carregar formas de pagamento
            formasPagamento = FXCollections.observableArrayList(formaPagamentoDAO.listarTodos());
            cbFormaPagamento.setItems(formasPagamento);

        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao carregar dados: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void adicionarProduto() {
        Produto produtoSelecionado = cbProduto.getValue();
        Integer quantidade = spnQuantidade.getValue();

        if (produtoSelecionado == null) {
            mostrarAlerta("Aviso", "Selecione um produto para adicionar.", Alert.AlertType.WARNING);
            return;
        }

        if (quantidade <= 0) {
            mostrarAlerta("Aviso", "A quantidade deve ser maior que zero.", Alert.AlertType.WARNING);
            return;
        }

        // Verificar estoque
        if (quantidade > produtoSelecionado.getQuantidadeDisponivel()) {
            mostrarAlerta("Estoque Insuficiente", 
                "Quantidade solicitada: " + quantidade + 
                "\nEstoque disponível: " + produtoSelecionado.getQuantidadeDisponivel(), 
                Alert.AlertType.WARNING);
            return;
        }

        // Calcular subtotal
        double subtotal = produtoSelecionado.getValorVenda() * quantidade;

        // Adicionar à lista
        ItemVenda item = new ItemVenda(
            produtoSelecionado.getIdProduto(),
            produtoSelecionado.getProduto(),
            quantidade,
            produtoSelecionado.getValorVenda(),
            subtotal
        );

        itensVenda.add(item);
        atualizarTotais();
        limparCamposProduto();
    }

    @FXML
    private void salvarVenda() {
        if (!validarVenda()) {
            return;
        }

        try {
            Venda venda = new Venda();
            
            // Dados básicos
            venda.setClienteId(cbCliente.getValue().getIdCliente());
            venda.setStatus(cbStatus.getValue());
            venda.setDataVenda(txtDataVenda.getText());
            venda.setTotal(totalVenda);
            venda.setFormaPagamentoId(cbFormaPagamento.getValue().getIdForma());
            venda.setParcelas(spnParcelas.getValue());
            venda.setValorParcelas(Double.parseDouble(txtValorParcela.getText().replace("R$ ", "").replace(",", ".")));
            
            // Observações (convertendo para bytes)
            if (!taObservacao.getText().isEmpty()) {
                venda.setObservacao(taObservacao.getText().getBytes());
            }

            // Salvar venda
            vendaService.salvar(venda);

            // TODO: Salvar itens da venda (precisa da tabela venda_produtos)

            mostrarAlerta("Sucesso", "Venda registrada com sucesso!", Alert.AlertType.INFORMATION);
            novaVenda();

        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao salvar venda: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void novaVenda() {
        // Limpar campos
        cbCliente.setValue(null);
        cbStatus.setValue("Pendente");
        cbFormaPagamento.setValue(null);
        taObservacao.clear();
        
        // Limpar produtos
        itensVenda.clear();
        
        // Configurar data atual
        txtDataVenda.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        
        // Resetar totais
        totalVenda = 0.0;
        totalItens = 0;
        atualizarTotais();
        atualizarResumo();
        
        // Focar no primeiro campo
        cbCliente.requestFocus();
    }

    @FXML
    private void cancelarVenda() {
        novaVenda();
        mostrarAlerta("Informação", "Venda cancelada.", Alert.AlertType.INFORMATION);
    }

    private void calcularSubtotal() {
        Produto produto = cbProduto.getValue();
        Integer quantidade = spnQuantidade.getValue();
        
        if (produto != null && quantidade != null) {
            double subtotal = produto.getValorVenda() * quantidade;
            txtSubtotal.setText(String.format("R$ %.2f", subtotal));
        }
    }

    private void calcularParcelas() {
        if (totalVenda > 0 && spnParcelas.getValue() > 0) {
            double valorParcela = totalVenda / spnParcelas.getValue();
            txtValorParcela.setText(String.format("R$ %.2f", valorParcela));
        } else {
            txtValorParcela.setText("R$ 0,00");
        }
        atualizarResumo();
    }

    private void atualizarTotais() {
        totalVenda = 0.0;
        totalItens = 0;

        for (ItemVenda item : itensVenda) {
            totalVenda += item.getSubtotal();
            totalItens += item.getQuantidade();
        }

        lblTotalItens.setText("Total de Itens: " + totalItens);
        lblTotalVenda.setText("Total da Venda: R$ " + String.format("%.2f", totalVenda));
        
        calcularParcelas();
    }

    private void atualizarResumo() {
        // Cliente
        if (cbCliente.getValue() != null) {
            lblClienteSelecionado.setText("Cliente: " + cbCliente.getValue().getCliente());
        } else {
            lblClienteSelecionado.setText("Cliente: -");
        }

        // Data
        lblDataVenda.setText("Data: " + txtDataVenda.getText());

        // Forma de pagamento
        if (cbFormaPagamento.getValue() != null) {
            lblFormaPagamento.setText("Forma: " + cbFormaPagamento.getValue().getForma());
        } else {
            lblFormaPagamento.setText("Forma: -");
        }

        // Parcelas
        lblParcelas.setText("Parcelas: " + spnParcelas.getValue() + "x");
    }

    private void limparCamposProduto() {
        cbProduto.setValue(null);
        spnQuantidade.getValueFactory().setValue(1);
        txtPrecoUnitario.clear();
        txtSubtotal.clear();
    }

    private boolean validarVenda() {
        if (cbCliente.getValue() == null) {
            mostrarAlerta("Validação", "Selecione um cliente.", Alert.AlertType.WARNING);
            cbCliente.requestFocus();
            return false;
        }

        if (cbStatus.getValue() == null) {
            mostrarAlerta("Validação", "Selecione o status da venda.", Alert.AlertType.WARNING);
            cbStatus.requestFocus();
            return false;
        }

        if (txtDataVenda.getText().isEmpty()) {
            mostrarAlerta("Validação", "Informe a data da venda.", Alert.AlertType.WARNING);
            txtDataVenda.requestFocus();
            return false;
        }

        if (cbFormaPagamento.getValue() == null) {
            mostrarAlerta("Validação", "Selecione a forma de pagamento.", Alert.AlertType.WARNING);
            cbFormaPagamento.requestFocus();
            return false;
        }

        if (itensVenda.isEmpty()) {
            mostrarAlerta("Validação", "Adicione pelo menos um produto à venda.", Alert.AlertType.WARNING);
            cbProduto.requestFocus();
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

    // Classe interna para representar itens da venda
    public static class ItemVenda {
        private final Integer produtoId;
        private final String nomeProduto;
        private final Integer quantidade;
        private final Double precoUnitario;
        private final Double subtotal;

        public ItemVenda(Integer produtoId, String nomeProduto, Integer quantidade, Double precoUnitario, Double subtotal) {
            this.produtoId = produtoId;
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
            this.subtotal = subtotal;
        }

        // Getters
        public Integer getProdutoId() { return produtoId; }
        public String getNomeProduto() { return nomeProduto; }
        public Integer getQuantidade() { return quantidade; }
        public Double getPrecoUnitario() { return precoUnitario; }
        public Double getSubtotal() { return subtotal; }
        public String getRemoverButton() { return "Remover"; }
    }
}