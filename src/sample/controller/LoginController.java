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
import sample.model.*;
import sample.session.Sessao;

import java.io.IOException;

public class LoginController {

    // Stage que será injetado pelo Main
    private Stage stage;

    // ====== Injeção feita pelo Main ======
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
        System.out.println("[DEBUG] initialize chamado");
        btnFechar.toFront();
        btnMinimizar.toFront();
    }

    // ====== Configura botões após receber o Stage ======
    private void configurarBotoes() {
        if (btnFechar != null)
            btnFechar.setOnAction(this::fecharL);

        if (btnMinimizar != null)
            btnMinimizar.setOnAction(this::minimizarL);

        System.out.println("[DEBUG] Botões configurados no setStage()");
    }

    // ====== Botões Fechar / Minimizar ======
    @FXML
    private void fecharL(ActionEvent event) {
        if (stage != null) stage.close();
        else ((Stage)((Node)event.getSource()).getScene().getWindow()).close();
    }

    @FXML
    private void minimizarL(ActionEvent event) {
        if (stage != null) stage.setIconified(true);
        else ((Stage)((Node)event.getSource()).getScene().getWindow()).setIconified(true);
    }


    // =========================================================================
    //                           AÇÃO DE LOGIN
    // =========================================================================
    @FXML
    public void entrar(ActionEvent event) throws IOException {

        String usuario = txtUsuario.getText();
        String senha = txtSenha.getText();

        // ========= SIMULAÇÃO DE LOGIN ==========
        // Aqui você depois substitui pelo seu DAO
        Usuario userLogado = autenticarUsuarioFake(usuario, senha);
        // ========================================

        if (userLogado == null) {
            erro("Usuário ou senha incorretos!");
            return;
        }

        // 🔒 BLOQUEIO DE CLIENTE
        if (userLogado instanceof Cliente) {
            erro("Clientes não têm acesso ao sistema!");
            return;
        }

        // Salva o usuário na sessão global
        Sessao.setUsuarioLogado(userLogado);

        // Abre a tela principal
        abrirTelaPrincipal(event);

        // Fecha a tela de login
        if (stage != null) stage.close();
        else ((Stage)((Node)event.getSource()).getScene().getWindow()).close();
    }


    // =========================================================================
    //                       MÉTODO PARA ABRIR A TELA PRINCIPAL
    // =========================================================================
    private void abrirTelaPrincipal(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/sample/resources/views/TelaPrincipal.fxml"));
        Parent root = loader.load();

        // <- enviar usuario para a tela principal
        TelaPrincipalController controller = loader.getController();
        controller.exibirUsuario(Sessao.getUsuarioLogado());

        Stage novaTela = new Stage();
        novaTela.initStyle(StageStyle.UNDECORATED);
        novaTela.setScene(new Scene(root));
        novaTela.centerOnScreen();
        novaTela.show();
    }


    // =========================================================================
    //                       MENSAGEM DE ERRO
    // =========================================================================
    private void erro(String msg) {
        lblMensagem.setText(msg);
        lblMensagem.setStyle("-fx-text-fill: #ff4444;");
    }


    // =========================================================================
    //                  AUTENTICAÇÃO SIMULADA (REMOVER DEPOIS)
    // =========================================================================
    private Usuario autenticarUsuarioFake(String u, String s) {

        // login admin / 123
        if (u.equals("admin") && s.equals("123")) {
            Administrador a = new Administrador();
            a.setNomeUsu("Administrador do Sistema");
            a.setEmail("admin@teste.com");
            return a;
        }

        // login prof / 123
        if (u.equals("prof") && s.equals("123")) {
            Profissional p = new Profissional();
            p.setNomeUsu("Carla Silva - Esteticista");
            p.setEmail("carla@teste.com");
            return p;
        }

        // login cliente / 123  (vai bloquear)
        if (u.equals("cliente") && s.equals("123")) {
            Cliente c = new Cliente();
            c.setNomeUsu("Cliente Teste");
            return c;
        }

        return null;
    }
}
