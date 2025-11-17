package sample.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.stage.StageStyle;
import sample.model.*; // importa Usuario, Administrador, Profissional, Cliente

import java.io.IOException;

public class LoginController {

    // Stage que será injetado pelo Main
    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage;
        configurarBotoes();
    }

    // ====== FXML fields ======
    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtSenha;
    @FXML private Label lblMensagem;
    @FXML private Button btnFechar;
    @FXML private Button btnMinimizar;

    @FXML
    public void initialize() {
        btnFechar.toFront();
        btnMinimizar.toFront();
        System.out.println("[DEBUG] initialize chamado");
    }

    private void configurarBotoes() {
        if (btnFechar != null)
            btnFechar.setOnAction(this::fecharL);

        if (btnMinimizar != null)
            btnMinimizar.setOnAction(this::minimizarL);

        System.out.println("[DEBUG] Botões de fechar e minimizar configurados no setStage()");
    }

    // ====== Botões Fechar / Minimizar ======
    @FXML
    private void fecharL(ActionEvent event) {
        if (stage != null) {
            stage.close();
            return;
        }
        Stage s = (Stage) ((Node) event.getSource()).getScene().getWindow();
        s.close();
    }

    @FXML
    private void minimizarL(ActionEvent event) {
        if (stage != null) {
            stage.setIconified(true);
            return;
        }
        Stage s = (Stage) ((Node) event.getSource()).getScene().getWindow();
        s.setIconified(true);
    }

    // ============================================================
    // 🔐 LOGIN
    // ============================================================
    @FXML
    public void entrar(ActionEvent event) throws IOException {

        String usuario = txtUsuario.getText();
        String senha = txtSenha.getText();

        Usuario usuarioLogado = autenticar(usuario, senha);

        if (usuarioLogado == null) {
            lblMensagem.setText("Usuário ou senha incorretos!");
            lblMensagem.setStyle("-fx-text-fill: #ff4444;");
            return;
        }

        lblMensagem.setText("Login bem-sucedido!");
        lblMensagem.setStyle("-fx-text-fill: #D4AF37;");

        // ============================================================
        // 📌 ABRE TELA PRINCIPAL RECEBENDO O USUÁRIO
        // ============================================================
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/sample/resources/views/TelaPrincipal.fxml")
        );

        Parent root = loader.load();

        // Pega o controller
        TelaPrincipalController controller = loader.getController();

        // Envia o usuário logado
        controller.exibirUsuario(usuarioLogado);

        // Abre nova janela
        Stage novaTela = new Stage();
        novaTela.initStyle(StageStyle.UNDECORATED);
        novaTela.setScene(new Scene(root));
        novaTela.show();

        // Fecha janela de login
        if (stage != null) {
            stage.close();
        } else {
            ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
        }
    }

    // ============================================================
    // 🔍 AUTENTICAÇÃO DE TESTE (PODE TROCAR POR BANCO DE DADOS)
    // ============================================================
    private Usuario aut
