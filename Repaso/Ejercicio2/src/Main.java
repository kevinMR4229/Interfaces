import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application{


    @Override
    public void start(Stage stage) throws Exception {
        BorderPane raiz = new BorderPane();
        
        //Declaro la cabecera con sus componentes
        VBox cabecera = new VBox();
        Label titulo = new Label("Panel Control");
        Button btnArchivo = new Button("Archivo");
        Button btnEditat = new Button("Editat");
        Button btnAyuda = new Button("Ayuda");
        HBox menu = new HBox();
        menu.getChildren().addAll(btnArchivo, btnEditat, btnAyuda);
        cabecera.getChildren().addAll(titulo, menu);
        cabecera.setPadding(10F);

        raiz.setTop(cabecera);





        Scene scene = new Scene(raiz);

        stage.setTitle("Ventana");
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) throws Exception {
        launch(args);
    }

    
}
