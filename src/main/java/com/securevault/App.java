package com.securevault;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Point d'entree de SecureVault.
 *
 * <p>Racine de composition : c'est ici, et nulle part ailleurs, que l'on
 * assemble les objets applicatifs (services, repositories) avant de les
 * injecter dans les controleurs. Aucun singleton statique.</p>
 */
public final class App extends Application {

    private static final String MAIN_VIEW = "/fxml/MainView.fxml";
    private static final String BASE_STYLESHEET = "/css/base.css";
    private static final String THEME_STYLESHEET = "/css/theme-vault.css";

    private static final double INITIAL_WIDTH = 1180;
    private static final double INITIAL_HEIGHT = 760;
    private static final double MIN_WIDTH = 980;
    private static final double MIN_HEIGHT = 640;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(requireResource(MAIN_VIEW));
        Parent root = loader.load();

        Scene scene = new Scene(root, INITIAL_WIDTH, INITIAL_HEIGHT);

        // Ordre important : la base pose la structure, le theme surcharge les tokens.
        scene.getStylesheets().addAll(
                requireResource(BASE_STYLESHEET).toExternalForm(),
                requireResource(THEME_STYLESHEET).toExternalForm());

        stage.setTitle("SecureVault");
        stage.setMinWidth(MIN_WIDTH);
        stage.setMinHeight(MIN_HEIGHT);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Charge une ressource du classpath et echoue tot avec un message clair
     * si elle manque (un FXML absent provoque sinon un NPE opaque).
     */
    private static URL requireResource(String path) throws IOException {
        URL url = App.class.getResource(path);
        if (url == null) {
            throw new IOException("Ressource introuvable dans le classpath : " + path);
        }
        return Objects.requireNonNull(url);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
