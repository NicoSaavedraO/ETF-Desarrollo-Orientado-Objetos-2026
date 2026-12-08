import javafx.application.Application;
import javafx.stage.Stage;
import controller.MainController;
import dao.ClienteDAO;
import dao.ClienteDaoJdbc;
import dao.OrdenImpresionDAO;
import dao.OrdenImpresionDaoJdbc;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import repository.EcoPrintRepository;


public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        ClienteDAO clienteDAO = new ClienteDaoJdbc();
        OrdenImpresionDAO ordenDAO = new OrdenImpresionDaoJdbc();

        EcoPrintRepository repository = new EcoPrintRepository(clienteDAO, ordenDAO);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/MainView.fxml"));
        Scene scene = new Scene(loader.load());

        scene.getStylesheets().add(getClass().getResource("/css/EcoPrint.css").toExternalForm());

        MainController mainController = loader.getController();
        mainController.setRepository(repository);

        primaryStage.setTitle("EcoPrint — Sistema de Gestión de Órdenes de Impresión");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
