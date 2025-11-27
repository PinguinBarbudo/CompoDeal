package fahen.com.controller;

import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class AdminController {

    @FXML private HBox mainContainer;
    @FXML private VBox sidebar;
    @FXML private AnchorPane adminContentArea;
    @FXML private VBox welcomeContent;
    @FXML private Button btnExpandirMenu;
    @FXML private Button btnRetrairMenu;
    
    // Botões do menu administrativo
    @FXML private Button btnCompraProdutos;
    @FXML private Button btnCompraInsumos;
    @FXML private Button btnGestaoEstoque;
    @FXML private Button btnAjustesEstoque;
    @FXML private Button btnRelatorios;
    @FXML private Button btnFluxoCaixa;
    @FXML private Button btnParametros;
    @FXML private Button btnBackup;
    @FXML private Button btnVoltarDashboard;

    private boolean menuRetraido = false;

    @FXML
    private void initialize() {
        // Configurar estado inicial
        setActiveButton(null);
        showWelcomeContent();
        menuRetraido = false;
        atualizarVisibilidadeMenu();
    }

    // Controle do menu retrátil
    @FXML
    private void retrairMenu() {
        if (!menuRetraido) {
            TranslateTransition transition = new TranslateTransition(Duration.millis(300), sidebar);
            transition.setToX(-sidebar.getWidth());
            transition.setOnFinished(e -> {
                sidebar.setVisible(false);
                menuRetraido = true;
                atualizarVisibilidadeMenu();
            });
            transition.play();
        }
    }

    @FXML
    private void expandirMenu() {
        if (menuRetraido) {
            sidebar.setVisible(true);
            TranslateTransition transition = new TranslateTransition(Duration.millis(300), sidebar);
            transition.setToX(0);
            transition.setOnFinished(e -> {
                menuRetraido = false;
                atualizarVisibilidadeMenu();
            });
            transition.play();
        }
    }

    private void atualizarVisibilidadeMenu() {
        btnExpandirMenu.setVisible(menuRetraido);
        btnRetrairMenu.setVisible(!menuRetraido);
    }

    // Métodos de navegação (agora retraem o menu automaticamente)
    @FXML
    private void showCompraProdutos() {
        setActiveButton(btnCompraProdutos);
        loadContent("/fahen/com/view/CompraProdView.fxml");
        retrairMenu(); // Retrai o menu após seleção
    }

    @FXML
    private void showCompraInsumos() {
        setActiveButton(btnCompraInsumos);
        showPlaceholder("Compra de Insumos", "Módulo em desenvolvimento");
        retrairMenu();
    }

    @FXML
    private void showGestaoEstoque() {
        setActiveButton(btnGestaoEstoque);
        showPlaceholder("Gestão de Estoque", "Módulo em desenvolvimento");
        retrairMenu();
    }

    @FXML
    private void showAjustesEstoque() {
        setActiveButton(btnAjustesEstoque);
        showPlaceholder("Ajustes de Estoque", "Módulo em desenvolvimento");
        retrairMenu();
    }

    @FXML
    private void showRelatorios() {
        setActiveButton(btnRelatorios);
        showPlaceholder("Relatórios Financeiros", "Módulo em desenvolvimento");
        retrairMenu();
    }

    @FXML
    private void showFluxoCaixa() {
        setActiveButton(btnFluxoCaixa);
        showPlaceholder("Fluxo de Caixa", "Módulo em desenvolvimento");
        retrairMenu();
    }

    @FXML
    private void showParametros() {
        setActiveButton(btnParametros);
        showPlaceholder("Parâmetros do Sistema", "Módulo em desenvolvimento");
        retrairMenu();
    }

    @FXML
    private void showBackup() {
        setActiveButton(btnBackup);
        showPlaceholder("Backup & Restauração", "Módulo em desenvolvimento");
        retrairMenu();
    }

    @FXML
    private void voltarDashboard() {
        try {
            Stage stage = (Stage) btnVoltarDashboard.getScene().getWindow();
            stage.close();
            
            Parent root = FXMLLoader.load(getClass().getResource("/fahen/com/view/DashboardView.fxml"));
            Stage dashboardStage = new Stage();
            dashboardStage.setScene(new javafx.scene.Scene(root, 1200, 700));
            dashboardStage.setTitle("CompoDeal - Dashboard");
            dashboardStage.setMaximized(true);
            dashboardStage.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Métodos auxiliares (mantidos da versão anterior)
    private void setActiveButton(Button activeButton) {
        Button[] buttons = {
            btnCompraProdutos, btnCompraInsumos, btnGestaoEstoque, 
            btnAjustesEstoque, btnRelatorios, btnFluxoCaixa, 
            btnParametros, btnBackup
        };
        
        for (Button button : buttons) {
            if (button != null) {
                button.getStyleClass().removeAll("active");
                if (button != activeButton) {
                    button.getStyleClass().add("admin-menu-button");
                }
            }
        }
        
        if (activeButton != null) {
            activeButton.getStyleClass().add("active");
        }
    }

    private void showContent(Node content) {
        adminContentArea.getChildren().clear();
        adminContentArea.getChildren().add(content);
        AnchorPane.setBottomAnchor(content, 0.0);
        AnchorPane.setLeftAnchor(content, 0.0);
        AnchorPane.setRightAnchor(content, 0.0);
        AnchorPane.setTopAnchor(content, 0.0);
    }

    private void showWelcomeContent() {
        adminContentArea.getChildren().clear();
        adminContentArea.getChildren().add(welcomeContent);
        AnchorPane.setBottomAnchor(welcomeContent, 0.0);
        AnchorPane.setLeftAnchor(welcomeContent, 0.0);
        AnchorPane.setRightAnchor(welcomeContent, 0.0);
        AnchorPane.setTopAnchor(welcomeContent, 0.0);
    }

    private void loadContent(String fxmlPath) {
        try {
            Parent content = FXMLLoader.load(getClass().getResource(fxmlPath));
            showContent(content);
        } catch (IOException e) {
            showPlaceholder("Erro", "Não foi possível carregar o módulo: " + e.getMessage());
        }
    }

    private void showPlaceholder(String titulo, String mensagem) {
        VBox placeholder = new VBox();
        placeholder.setStyle("-fx-alignment: center; -fx-spacing: 20; -fx-padding: 50;");
        
        Label titleLabel = new Label(titulo);
        titleLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");
        
        Label messageLabel = new Label(mensagem);
        messageLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #7f8c8d;");
        
        placeholder.getChildren().addAll(titleLabel, messageLabel);
        showContent(placeholder);
    }
}