package application;
/**
 * Name: Luis Daniel Reyes Arias
 * Project: CMSC 315 Project 4
 * Date: August 3, 2026
 * Description: A class that defines the graph using an adjacency list.
 * It includes methods to add vertices, edges, check connectivity, cycles, and perform DFS/BFS.
 */

import java.util.*;

public class Graph {
    private Map<String, Vertex> vertices = new HashMap<>();
    private Map<String, List<String>> adjacencyList = new HashMap<>();

    public void addVertex(Vertex v) {
        vertices.put(v.getName(), v);
        adjacencyList.put(v.getName(), new ArrayList<>());
    }

    public boolean addEdge(String name1, String name2) {
        if (!vertices.containsKey(name1) || !vertices.containsKey(name2)) {
            return false; // One or both vertices do not exist
        }
        adjacencyList.get(name1).add(name2);
        adjacencyList.get(name2).add(name1); // Undirected graph
        return true;
    }

    public Vertex getVertex(String name) {
        return vertices.get(name);
    }

    // Method for Depth First Search (DFS)
    public List<String> getDFS() {
        List<String> result = new ArrayList<>();
        if (vertices.isEmpty() || !vertices.containsKey("A")) return result;
        
        Set<String> visited = new HashSet<>();
        dfsHelper("A", visited, result);
        return result;
    }

    private void dfsHelper(String current, Set<String> visited, List<String> result) {
        visited.add(current);
        result.add(current);
        for (String neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited, result);
            }
        }
    }

    // Method for Breadth First Search (BFS)
    public List<String> getBFS() {
        List<String> result = new ArrayList<>();
        if (vertices.isEmpty() || !vertices.containsKey("A")) return result;

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        
        queue.add("A");
        visited.add("A");

        while (!queue.isEmpty()) {
            String current = queue.poll();
            result.add(current);

            for (String neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return result;
    }

    // Checks whether the graph is connected
    public boolean isConnected() {
        if (vertices.isEmpty()) return true;
        List<String> reachableNodes = getDFS(); // Assuming it starts at "A"
        return reachableNodes.size() == vertices.size();
    }

    // Checks whether the graph has cycles using DFS
    public boolean hasCycles() {
        Set<String> visited = new HashSet<>();
        for (String startNode : vertices.keySet()) {
            if (!visited.contains(startNode)) {
                if (cycleHelper(startNode, visited, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean cycleHelper(String current, Set<String> visited, String parent) {
        visited.add(current);
        for (String neighbor : adjacencyList.get(current)) {
            if (!visited.contains(neighbor)) {
                if (cycleHelper(neighbor, visited, current)) {
                    return true;
                }
            } else if (!neighbor.equals(parent)) {
                return true; // Cycle found
            }
        }
        return false;
    }
}
