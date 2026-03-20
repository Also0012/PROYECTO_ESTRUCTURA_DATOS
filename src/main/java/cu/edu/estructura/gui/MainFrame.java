package cu.edu.estructura.gui;

import cu.edu.estructura.logic.CountingSortManager;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Arrays;

/**
 * Clase encargada de la interfaz gráfica de usuario utilizando JavaFX.
 * Proporciona controles para la entrada de datos y visualización de resultados.
 */
public class MainFrame extends Application {

    private CountingSortManager manager = new CountingSortManager();
    private TextField inputField;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Sistema de Ordenamiento por Conteo");

        // Configuración de componentes
        Label instructionLabel = new Label("Ingrese números enteros separados por comas:");
        inputField = new TextField();
        inputField.setPromptText("Ejemplo: 10, -5, 20, 2, 8");

        Button sortButton = new Button("Ordenar y Procesar");
        sortButton.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white;");
        
        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPromptText("Los resultados aparecerán aquí...");

        // Evento del botón
        sortButton.setOnAction(e -> handleSort());

        // Diseño de la disposición (Layout)
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(instructionLabel, inputField, sortButton, outputArea);

        Scene scene = new Scene(layout, 450, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleSort() {
        try {
            String text = inputField.getText();
            if (text.isEmpty()) return;

            // Conversión de entrada a arreglo de enteros
            int[] data = Arrays.stream(text.split(","))
                               .map(String::trim)
                               .mapToInt(Integer::parseInt)
                               .toArray();

            outputArea.appendText("Entrada original: " + Arrays.toString(data) + "\n");

            // Ejecución del algoritmo
            int[] sortedData = manager.sort(data);

            outputArea.appendText("Arreglo ordenado: " + Arrays.toString(sortedData) + "\n");
            outputArea.appendText("--------------------------------------------\n");

        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de entrada");
            alert.setHeaderText(null);
            alert.setContentText("Por favor, asegúrese de ingresar solo números enteros separados por comas.");
            alert.showAndWait();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}