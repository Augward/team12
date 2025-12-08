import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.concurrent.*;

public class ServerApplication extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Loads in the FXML file. Makes a new instance of Server and adds the ServerController as the parameter.
     * Makes the window with the loaded FXML and displays it to the screen. Makes an executor service and runs
     * the runServer method.
     * @param primaryStage Window
     * @throws IOException IOException
     */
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

        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.submit(serv::runServer);
    }


}
