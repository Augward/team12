import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import java.io.IOException;
public class ServerApplication extends Application {

    public static void main(String[] args) {
        launch(args);

    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ServerPanel.fxml"));
        Parent root = loader.load();

        ServerController controller = loader.getController();
        Server serv = new Server(controller);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Server");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Avoid freezing the JavaFX thread
        new Thread(new Runnable() { //TODO
            @Override
            public void run() {
                serv.runServer();
            }
        }).start();
    }


}
