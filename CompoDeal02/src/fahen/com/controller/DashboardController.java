package fahen.com.controller;

import java.io.IOException;
import java.net.URL;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardController {

    @FXML private AnchorPane contentArea;
    @FXML private Label contentTitle;
    @FXML private VBox dashboardContent;
    
    // Botões do menu
    @FXML private Button btnDashboard;
    @FXML private Button btnClientes;
    @FXML private Button btnProdutos;
    @FXML private Button btnVendas;
    @FXML private Button btnFornecedores;
    @FXML private Button btnRelatorios;
    @FXML private Button btnConfiguracoes;
    @FXML private Button btnSair;

    @FXML
    private void initialize() {
        // Configurar estado inicial
        setActiveButton(btnDashboard);
        showDashboard();
    }

    // Métodos de navegação
    
    @FXML
    private void showAdministrativo() {
        setActiveButton(btnConfiguracoes); // Ou crie um botão específico "Administrativo"
        contentTitle.setText("Área Administrativa");
        loadContent("/fahen/com/view/AdminView.fxml");
    }
    
    @FXML
    private void showDashboard() {
        setActiveButton(btnDashboard);
        contentTitle.setText("Dashboard Principal");
        showContent(dashboardContent);
    }

    @FXML
    private void showClientes() {
        setActiveButton(btnClientes);
        contentTitle.setText("Gerenciar Clientes");
        loadContent("/fahen/com/view/ClientesView.fxml");
    }

    @FXML
    private void showProdutos() {
        setActiveButton(btnProdutos);
        contentTitle.setText("Gerenciar Produtos");
        loadContent("/fahen/com/view/ProdutosView.fxml");
    }

    @FXML
    private void showVendas() {
        setActiveButton(btnVendas);
        contentTitle.setText("Gerenciar Vendas");
        loadContent("/fahen/com/view/VendasView.fxml");
    }
    
    @FXML
    private void showFornecedores() {
        setActiveButton(btnFornecedores);
        contentTitle.setText("Gerenciar Fornecedores");
        loadContent("/fahen/com/view/FornecedoresView.fxml");
    }

    @FXML
    private void showRelatorios() {
        setActiveButton(btnRelatorios);
        contentTitle.setText("Relatórios");
        loadContent("/fahen/com/view/RelatoriosView.fxml");
    }

    @FXML
    private void showConfiguracoes() {
        setActiveButton(btnConfiguracoes);
        contentTitle.setText("Configurações");
        loadContent("/fahen/com/view/ConfiguracoesView.fxml");
    }

    @FXML
    private void sair() {
        try {
            // Fechar dashboard
            Stage stage = (Stage) btnSair.getScene().getWindow();
            stage.close();
            
            // Reabrir login
            Parent root = FXMLLoader.load(getClass().getResource("/fahen/com/view/LoginView.fxml"));
            Stage loginStage = new Stage();
            loginStage.setScene(new javafx.scene.Scene(root, 400, 500));
            loginStage.setTitle("CompoDeal - Login");
            loginStage.show();
            
        } catch (IOException e) {
            showAlert("Erro", "Não foi possível sair do sistema: " + e.getMessage());
        }
    }

    // Métodos auxiliares
    private void setActiveButton(Button activeButton) {
        // Resetar todos os botões
        Button[] buttons = {btnDashboard, btnClientes, btnProdutos, btnVendas, 
                          btnFornecedores, btnRelatorios, btnConfiguracoes};
        
        for (Button button : buttons) {
            if (button != null) {
                button.getStyleClass().removeAll("active");
                if (button != activeButton) {
                    button.getStyleClass().add("menu-button");
                }
            }
        }
        
        // Ativar botão selecionado
        if (activeButton != null) {
            activeButton.getStyleClass().add("active");
        }
    }

    private void showContent(Node content) {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(content);
        AnchorPane.setBottomAnchor(content, 0.0);
        AnchorPane.setLeftAnchor(content, 0.0);
        AnchorPane.setRightAnchor(content, 0.0);
        AnchorPane.setTopAnchor(content, 0.0);
    }

    private void loadContent(String fxmlPath) {
    	try {
            // Tente carregar com caminho absoluto
            URL resourceUrl = getClass().getResource(fxmlPath);
            if (resourceUrl == null) {
                System.err.println("Arquivo não encontrado: " + fxmlPath);
                showPlaceholderContent();
                return;
            }
            
            Parent content = FXMLLoader.load(resourceUrl);
            showContent(content);
            
        } catch (IOException e) {
            System.err.println("Erro ao carregar " + fxmlPath + ": " + e.getMessage());
            showPlaceholderContent();
        }
    }

    private void showPlaceholderContent() {
        VBox placeholder = new VBox();
        placeholder.setStyle("-fx-alignment: center; -fx-spacing: 20;");
        
        Label placeholderLabel = new Label("Módulo em Desenvolvimento");
        placeholderLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #666;");
        
        Label infoLabel = new Label("Esta funcionalidade será implementada em breve");
        infoLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #999;");
        
        placeholder.getChildren().addAll(placeholderLabel, infoLabel);
        showContent(placeholder);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}