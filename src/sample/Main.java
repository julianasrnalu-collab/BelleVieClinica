package sample;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import sample.controller.LoginController;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Carrega o arquivo FXML da tela de login
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/sample/resources/views/TelaLogin.fxml")
        );

        Parent root = loader.load();

        // Obtém o controller associado ao FXML
        LoginController controller = loader.getController();

        // Injeta o Stage dentro do controller
        controller.setStage(stage);   // ESSENCIAL

        // Remove bordas da janela
        stage.initStyle(StageStyle.UNDECORATED);

        // Cria e define a cena
        Scene scene = new Scene(root);
        stage.setScene(scene);

        // Centraliza a janela ao abrir
        stage.centerOnScreen();

        // Exibe
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
