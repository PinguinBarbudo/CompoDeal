// Adicione estas importações:
import fahen.com.dao.FormaPagamentoDAO;
import fahen.com.dao.impl.FormaPagamentoDAOImpl;
import fahen.com.model.FormaPagamento;
import fahen.com.service.FormaPagamentoService;

// No CompraProdController, adicione:
private FormaPagamentoService formaPagamentoService;

// No construtor, inicialize:
this.formaPagamentoService = new FormaPagamentoService(new FormaPagamentoDAOImpl());

// Substitua o método configurarComboboxes():
private void configurarComboboxes() {
    // Configurar ComboBox de status
    cbStatus.setItems(FXCollections.observableArrayList(
        "Pendente", "Confirmada", "Cancelada", "Recebida"
    ));
    
    // Configurar cell factories para mostrar nomes
    cbFornecedor.setCellFactory(param -> new javafx.scene.control.ListCell<Fornecedor>() {
        @Override
        protected void updateItem(Fornecedor item, boolean empty) {
            super.updateItem(item, empty);
            setText(empty || item == null ? "" : item.getFornecedor());
        }
    });
    
    cbFornecedor.setButtonCell(new javafx.scene.control.ListCell<Fornecedor>() {
        @Override
        protected void updateItem(Fornecedor item, boolean empty) {
            super.updateItem(item, empty);
            setText(empty || item == null ? "" : item.getFornecedor());
        }
    });

    cbProduto.setCellFactory(param -> new javafx.scene.control.ListCell<Produto>() {
        @Override
        protected void updateItem(Produto item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setText("");
            } else {
                String estoqueInfo = item.getQuantidadeDisponivel() != null ? 
                    " (Estoque: " + item.getQuantidadeDisponivel() + ")" : "";
                setText(item.getProduto() + estoqueInfo);
            }
        }
    });
    
    cbProduto.setButtonCell(new javafx.scene.control.ListCell<Produto>() {
        @Override
        protected void updateItem(Produto item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setText("");
            } else {
                setText(item.getProduto());
            }
        }
    });

    // Configurar ComboBox de formas de pagamento do banco
    configurarFormasPagamento();
}

// Adicione este método:
private void configurarFormasPagamento() {
    try {
        List<FormaPagamento> formasPagamento = formaPagamentoService.listar();
        cbFormaPagamento.setItems(FXCollections.observableArrayList(formasPagamento));
        
        // Configurar para mostrar apenas o campo "forma"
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
        
    } catch (Exception e) {
        mostrarAlerta("Erro", "Erro ao carregar formas de pagamento: " + e.getMessage(), Alert.AlertType.ERROR);
    }
}

// No método salvarCompra(), ajuste a forma de obter a forma de pagamento:
// Antes:
// compra.setFormaPagamento(cbFormaPagamento.getValue());
// Depois:
FormaPagamento formaSelecionada = cbFormaPagamento.getValue();
if (formaSelecionada != null) {
    compra.setFormaPagamento(formaSelecionada.getForma());
}