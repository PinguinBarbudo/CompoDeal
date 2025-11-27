package fahen.com.controller;

import java.io.IOException;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;
import fahen.com.dao.AcessoDAO;
import fahen.com.dao.impl.AcessoDAOImpl;
import fahen.com.model.Acesso;
import fahen.com.service.AcessoService;

public class LoginController {

    @FXML
    private TextField txtLogin;  // Mudei de txtUsuario para txtLogin

    @FXML
    private PasswordField txtSenha;

    @FXML
    private Label lblMensagem;

    @FXML
    private javafx.scene.control.Button btnEntrar;

    private int tentativasRestantes = 3;
    private boolean bloqueado = false;
    private AcessoService acessoService;

    public LoginController() {
        // Usando sua estrutura de injeção de DAO
        AcessoDAO acessoDAO = new AcessoDAOImpl();
        this.acessoService = new AcessoService(acessoDAO);
    }

    @FXML
    private void initialize() {
        // Focar automaticamente no campo login
        txtLogin.requestFocus();
    }

    @FXML
    private void handleLogin() {
        if (bloqueado) {
            lblMensagem.setText("Sistema bloqueado. Tente novamente mais tarde.");
            return;
        }

        String login = txtLogin.getText().trim();  // Mudei de usuario para login
        String senha = txtSenha.getText().trim();

        // Validação básica
        if (login.isEmpty() || senha.isEmpty()) {
            lblMensagem.setText("Por favor, preencha todos os campos.");
            aplicarEfeitoErro();
            return;
        }

        // Verificar credenciais usando SEU AcessoService
        if (validarCredenciais(login, senha)) {
            lblMensagem.setText("Login bem-sucedido!");
            lblMensagem.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            
            // Atualizar último acesso (seu toque pessoal)
            atualizarUltimoAcesso(login);
            
            // Delay para mostrar mensagem de sucesso
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(e -> {
                abrirDashboard();
                fecharLogin();
            });
            pause.play();
            
        } else {
            tentativasRestantes--;
            aplicarEfeitoErro();
            
            if (tentativasRestantes > 0) {
                lblMensagem.setText("Login ou senha inválidos. " + 
                    tentativasRestantes + " tentativa(s) restante(s).");
            } else {
                lblMensagem.setText("Sistema bloqueado por excesso de tentativas.");
                bloquearSistema();
            }
        }
    }

    private boolean validarCredenciais(String login, String senha) {
        try {
            // Usar SEU método buscarPorLogin
            Acesso acesso = acessoService.buscarPorLogin(login);
            
            // Verificar se encontrou o usuário E se a senha confere
            if (acesso != null && senha.equals(acesso.getSenha())) {
                return true;
            }
            return false;
            
        } catch (Exception e) {
            System.err.println("Erro ao validar credenciais: " + e.getMessage());
            lblMensagem.setText("Erro de conexão com o banco de dados.");
            return false;
        }
    }

    private void atualizarUltimoAcesso(String login) {
        try {
            Acesso acesso = acessoService.buscarPorLogin(login);
            if (acesso != null) {
                // Atualizar com data/hora atual (formato ISO)
                String dataAtual = java.time.LocalDateTime.now().toString();
                acesso.setUltimoAcesso(dataAtual);
                acessoService.salvar(acesso);
            }
        } catch (Exception e) {
            System.err.println("Erro ao atualizar último acesso: " + e.getMessage());
            // Não bloqueia o login se falhar
        }
    }

    // Métodos auxiliares (mantenha os mesmos)
    private void aplicarEfeitoErro() {
        lblMensagem.setStyle("-fx-text-fill: #ff4444; -fx-font-weight: bold;");
        aplicarAnimacaoErro(txtLogin);
        aplicarAnimacaoErro(txtSenha);
    }

    private void aplicarAnimacaoErro(TextField field) {
        javafx.animation.TranslateTransition shake = new javafx.animation.TranslateTransition(Duration.millis(50), field);
        shake.setFromX(0);
        shake.setByX(10);
        shake.setCycleCount(4);
        shake.setAutoReverse(true);
        shake.play();
        
        field.setStyle("-fx-border-color: #ff4444; -fx-border-width: 2;");
        
        PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(e -> field.setStyle(""));
        pause.play();
    }

    private void bloquearSistema() {
        bloqueado = true;
        btnEntrar.setDisable(true);
        txtLogin.setDisable(true);
        txtSenha.setDisable(true);
        
        PauseTransition pause = new PauseTransition(Duration.seconds(3));
        pause.setOnFinished(e -> System.exit(0));
        pause.play();
    }

    private void abrirDashboard() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fahen/com/view/DashboardView.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(root, 1200, 700));
            stage.setTitle("FahenOliver - Desenvolvimento de Sistemas");
            stage.setMaximized(true);
            stage.show();
        } catch (IOException e) {
            showAlert("Erro", "Não foi possível abrir o dashboard: " + e.getMessage());
        }
    }

    private void fecharLogin() {
        Stage stage = (Stage) txtLogin.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Método para pressionar Enter
    @FXML
    private void handleEnterPressed() {
        handleLogin();
    }
}