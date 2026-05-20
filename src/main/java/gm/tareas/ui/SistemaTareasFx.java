package gm.tareas.ui;

import gm.tareas.TareasApplication;
import gm.tareas.controlador.IndexControlador;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;

public class SistemaTareasFx extends Application {

    private ConfigurableApplicationContext applicationContext;

//    public static void main(String[] args) {
//        launch(args);
//    }

    @Override
    public void init() {
        this.applicationContext = new SpringApplicationBuilder(TareasApplication.class).run();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(TareasApplication.class.getResource("/templates/index.fxml"));
        loader.setControllerFactory(applicationContext::getBean); // Aqui se integran las tecnologias de javaFX con spring
        Scene scene = new Scene(loader.load());
        stage.setScene(scene); // Tecnicamente lo de arriba es para poner la escena que queremos mostrar al ususario final
        stage.show();//Pa que se visualice

    }

    @Override
    public void stop() {
        applicationContext.close();//para que se detenga el projecto al cerrar la app
        Platform.exit();
    }
}
