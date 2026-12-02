package application;
/**
 * Name: Luis Daniel Reyes Arias
 * Project: CMSC 315 Project 4
 * Date: August 3, 2026
 * Description: An extension of the JavaFX Pane class that visually displays the graph.
 * Contains an event handler for mouse clicks to create new vertices and a method to draw edges.
 */

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;

public class GraphPane extends Pane {
    private Graph graph;
    private char nextVertexName = 'A';

    public GraphPane(Graph graph) {
        this.graph = graph;
        
        // Event handler for mouse clicks
        this.setOnMouseClicked(e -> {
            if (nextVertexName > 'Z') return; // Simple limit up to Z
            
            String name = String.valueOf(nextVertexName);
            double x = e.getX();
            double y = e.getY();

            // Add to graph
            graph.addVertex(new Vertex(name, x, y));

            // Draw vertex (circle and text)
            Circle circle = new Circle(x, y, 5, Color.BLACK);
            Text text = new Text(x - 5, y - 15, name);
            this.getChildren().addAll(circle, text);

            nextVertexName++;
        });
    }

    public boolean drawEdge(String v1, String v2) {
        if (graph.addEdge(v1, v2)) {
            Vertex vertex1 = graph.getVertex(v1);
            Vertex vertex2 = graph.getVertex(v2);

            Line line = new Line(vertex1.getX(), vertex1.getY(), vertex2.getX(), vertex2.getY());
            this.getChildren().add(0, line); // Add to back so it doesn't cover circles
            return true;
        }
        return false;
    }
}
