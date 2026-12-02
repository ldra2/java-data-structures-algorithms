package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Project4 extends Application {

    private Graph graph = new Graph();
    private TextField outputField;

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        // Very light gray background for the drawing area
        root.setStyle("-fx-background-color: #F4F6F7; -fx-font-family: 'Segoe UI', sans-serif;"); 
        
        GraphPane graphPane = new GraphPane(graph);
        
        // --- TOP SECTION: Add Edges ---
        HBox topBox = new HBox(15);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(15));
        // White top bar with a subtle bottom border
        topBox.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #D5D8DC; -fx-border-width: 0 0 2 0;");
        
        Button btnAddEdge = new Button("Add Edge");
        styleButton(btnAddEdge, "#27AE60", "#1E8449"); // Green button
        
        Label lblV1 = new Label("Vertex 1:");
        lblV1.setFont(Font.font("System", FontWeight.BOLD, 12));
        TextField txtVertex1 = new TextField();
        txtVertex1.setPrefWidth(50);
        styleTextField(txtVertex1);
        
        Label lblV2 = new Label("Vertex 2:");
        lblV2.setFont(Font.font("System", FontWeight.BOLD, 12));
        TextField txtVertex2 = new TextField();
        txtVertex2.setPrefWidth(50);
        styleTextField(txtVertex2);
        
        topBox.getChildren().addAll(btnAddEdge, lblV1, txtVertex1, lblV2, txtVertex2);
        
        // --- BOTTOM SECTION: Analysis Buttons and Output ---
        VBox bottomBox = new VBox(15);
        bottomBox.setPadding(new Insets(15));
        // White bottom bar with top border
        bottomBox.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #D5D8DC; -fx-border-width: 2 0 0 0;");
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button btnIsConnected = new Button("Is Connected?");
        Button btnHasCycles = new Button("Has Cycles?");
        Button btnDFS = new Button("Depth First Search");
        Button btnBFS = new Button("Breadth First Search");
        
        // Modern blue style for analysis buttons
        styleButton(btnIsConnected, "#2980B9", "#1A5276");
        styleButton(btnHasCycles, "#2980B9", "#1A5276");
        styleButton(btnDFS, "#2980B9", "#1A5276");
        styleButton(btnBFS, "#2980B9", "#1A5276");
        
        buttonBox.getChildren().addAll(btnIsConnected, btnHasCycles, btnDFS, btnBFS);
        
        outputField = new TextField();
        outputField.setEditable(false);
        // "Terminal" style for the output console
        outputField.setStyle("-fx-background-color: #1C2833; -fx-text-fill: #2ECC71; -fx-font-family: 'Consolas'; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10; -fx-background-radius: 5;");
        
        bottomBox.getChildren().addAll(buttonBox, outputField);
        
        // --- ASSEMBLE THE VIEW ---
        root.setTop(topBox);
        root.setCenter(graphPane);
        root.setBottom(bottomBox);

        // --- EVENT HANDLERS ---
        btnAddEdge.setOnAction(e -> {
            String v1 = txtVertex1.getText().toUpperCase().trim();
            String v2 = txtVertex2.getText().toUpperCase().trim();
            if (v1.isEmpty() || v2.isEmpty()) {
                outputField.setText("Error: Please enter both vertices.");
                return;
            }
            if (!graphPane.drawEdge(v1, v2)) {
                outputField.setText("Error: One or both vertices do not exist.");
            } else {
                outputField.setText("Success: Edge added between " + v1 + " and " + v2);
                txtVertex1.clear();
                txtVertex2.clear();
            }
        });

        btnIsConnected.setOnAction(e -> {
            boolean connected = graph.isConnected();
            outputField.setText(connected ? "Result: The graph is connected." : "Result: The graph is NOT connected.");
        });

        btnHasCycles.setOnAction(e -> {
            boolean cycles = graph.hasCycles();
            outputField.setText(cycles ? "Result: The graph has cycles." : "Result: The graph doesn't have cycles.");
        });

        btnDFS.setOnAction(e -> {
            outputField.setText("DFS Path: " + String.join(" -> ", graph.getDFS()));
        });

        btnBFS.setOnAction(e -> {
            outputField.setText("BFS Path: " + String.join(" -> ", graph.getBFS()));
        });

        // Final window configuration
        Scene scene = new Scene(root, 700, 550);
        primaryStage.setTitle("Project 4");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // --- DESIGN METHODS (INTERNAL CSS) ---
    private void styleButton(Button btn, String color, String hoverColor) {
        String baseStyle = "-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5; -fx-padding: 8 15; -fx-cursor: hand;";
        String hoverStyle = "-fx-background-color: " + hoverColor + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5; -fx-padding: 8 15; -fx-cursor: hand;";
        
        btn.setStyle(baseStyle);
        // Hover effect (changes color when mouse passes over)
        btn.setOnMouseEntered(e -> btn.setStyle(hoverStyle));
        btn.setOnMouseExited(e -> btn.setStyle(baseStyle));
    }

    private void styleTextField(TextField txt) {
        txt.setStyle("-fx-background-radius: 5; -fx-border-radius: 5; -fx-border-color: #BDC3C7; -fx-padding: 5; -fx-alignment: center;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
