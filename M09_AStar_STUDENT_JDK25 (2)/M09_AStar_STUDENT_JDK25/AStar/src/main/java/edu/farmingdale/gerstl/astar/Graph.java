package edu.farmingdale.gerstl.astar;
/**
 * Gerstl Test Infrastructure. (c) 2025, v1.4 David Gerstl, all rights reserved
 * for use in my CSC programming classes, Displays all classes that implement the
 * RunTest interface and allows the user to run them. Displays the results of
 * the run.
 * V1.4 IntelliJ Migration
 */

import java.util.*;

// maybe embeded subclass
public class Graph {

    class Edge implements Comparable<Edge> {

        // not strictly necessary, list we are on determines fromNode
        int fromNode;
        int connectsToNode;
        double weight;
        Edge next;

        Edge(int from,
             int to, double weight
        ) {
            fromNode = from;
            connectsToNode = to;
            this.weight = weight;
            next = null;
        }

        public int compareTo(Edge e2) {
            if (weight == e2.weight) {
                return 0;
            }
            Double dist = weight - e2.weight;
            return (dist < 0) ? -1 : 1;
        }
    }

    class Node {

        // not strictly necessary, position in list = #
        int nodeNumber;
        String nodeName;
        // embedded graph has x, y coordinates
        int xCoordinate;
        int yCoordinate;

        void set(String name, int x, int y) {
            nodeName = name;
            xCoordinate = x;
            yCoordinate = y;
        }
    }
    // note that we can represent this as a list of nodes, with edges inside.
// this can also just be a 2 lists, edges and nodes.
    // maybe change this to arrays?
    List<Node> nodes;
    List<Edge> edges;
    Boolean directed;

    public Graph(int numberOfNodes, Boolean directed) {
        nodes = new ArrayList<Node>(); // List is an abstract type
        edges = new ArrayList<Edge>();
        for (int i = 0; i < numberOfNodes; ++i) {
            nodes.add(i, new Node());
            nodes.get(i).nodeNumber = i;
            edges.add(i, null);
        }
        this.directed = directed;
    }

    public Boolean setNode(int number, String name, int x, int y) {
        if (number >= nodes.size()) {
            return false;
        }
        nodes.get(number).set(name, x, y);
        return true;
    }

    public Boolean edgeExists(int fromNode, int toNode) {
        Edge iter = edges.get(fromNode);
        while (null != iter) {
            if (iter.connectsToNode == toNode) {
                return true;
            }
            iter = iter.next;
        } // while
        return false;
    }

    public int getNode(int xCoord, int yCoord) {
        for (int i = 0; i < nodes.size(); ++i) {
            Node theNode = nodes.get(i);
            if (theNode.xCoordinate == xCoord
                    && theNode.yCoordinate == yCoord) {
                return i;
            }
        }
        return -1;
    }

    public Boolean addEdge(int fromX, int fromY, int toX, int toY) {
        int fromNode = getNode(fromX, fromY);
        int toNode = getNode(toX, toY);
        if (-1 == fromNode || -1 == toNode) {
            return false;
        }
        return addEdge(fromNode, toNode);
    }

    double euclideanDistance(int fromNodeNumber, int toNodeNumber) {
        Node fromNode = nodes.get(fromNodeNumber);
        Node toNode = nodes.get(toNodeNumber);
        return Math.sqrt(Math.pow(fromNode.xCoordinate - toNode.xCoordinate, 2)
                + Math.pow(fromNode.yCoordinate - toNode.yCoordinate, 2));
    }
    // returns null for edges not found (so we can do negative
    public Double getEdge(int fromX, int fromY, int toX, int toY){
        int fromEdge = getNode(fromX, fromY);
        int toEdge = getNode(toX, toY);
        if (-1 == fromEdge || -1 == toEdge){
            return null;
        }
        return getEdge(fromEdge, toEdge);
    }

    // returns null for edges not found (so we can do negative
    public Double getEdge(int fromNode, int toNode) {
        Edge current = edges.get(fromNode);
        while (null != current){
            if (toNode == current.connectsToNode){
                return current.weight;
            }
            current = current.next;
        }
        return null;
    }
    public Boolean addEdge(int fromNode, int toNode) {
        // validate this is a new edge
        if (edgeExists(fromNode, toNode) || (!directed && edgeExists(toNode, fromNode))) {
            return false;
        }
        Double weight = euclideanDistance(fromNode, toNode);
        Edge newEdge = new Edge(fromNode, toNode, weight);
        newEdge.next = edges.get(fromNode);
        edges.set(fromNode, newEdge);
        if (!directed) {
            newEdge = new Edge(toNode, fromNode, weight);
            newEdge.next = edges.get(toNode);
            edges.set(toNode, newEdge);
        }
        return true;
    }

    // assume a connected graph? yes,
    // fix via check for infinate distance for forest.
    public Graph computeShortestPath(int fromNode) {
        // FILL IN
        int n = nodes.size();

        double[] dist = new double[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Double.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[fromNode] = 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> Double.compare(dist[a], dist[b])
        );

        pq.add(fromNode);

        while (!pq.isEmpty()) {

            int current = pq.poll();

            if (visited[current]) continue;
            visited[current] = true;

            System.out.println("Processing node: " + current);

            Edge edge = edges.get(current);

            while (edge != null) {

                int neighbor = edge.connectsToNode;
                double weight = edge.weight;

                if (visited[neighbor]) {
                    edge = edge.next;
                    continue;
                }

                double newDist = dist[current] + weight;

                if (newDist < dist[neighbor]) {
                    dist[neighbor] = newDist;
                    parent[neighbor] = current;
                    pq.add(neighbor);
                }

                edge = edge.next;
            }
        }

        Graph rv = new Graph(nodes.size(), directed);

        for (int i = 0; i < nodes.size(); i++) {
            Node nNode = nodes.get(i);
            rv.setNode(i, nNode.nodeName, nNode.xCoordinate, nNode.yCoordinate);
        }

        for (int i = 0; i < n; i++) {
            if (parent[i] != -1) {
                rv.addEdge(parent[i], i);
            }
        }

        return rv;
    }

    public Graph computeAStar(int fromNode, int toNode) {
        // FILL IN
        int n = nodes.size();

        double[] g = new double[n];
        double[] f = new double[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(g, Double.MAX_VALUE);
        Arrays.fill(f, Double.MAX_VALUE);
        Arrays.fill(parent, -1);

        g[fromNode] = 0;
        f[fromNode] = euclideanDistance(fromNode, toNode);

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> Double.compare(f[a], f[b])
        );

        pq.add(fromNode);

        while (!pq.isEmpty()) {

            int current = pq.poll();

            System.out.println("Processing node: " + current);

            if (current == toNode) break;

            if (visited[current]) continue;
            visited[current] = true;

            Edge edge = edges.get(current);

            while (edge != null) {

                int neighbor = edge.connectsToNode;
                double weight = edge.weight;

                if (visited[neighbor]) {
                    edge = edge.next;
                    continue;
                }

                double tempG = g[current] + weight;

                if (tempG < g[neighbor]) {
                    g[neighbor] = tempG;
                    parent[neighbor] = current;
                    f[neighbor] = g[neighbor] + euclideanDistance(neighbor, toNode);

                    pq.add(neighbor);
                }

                edge = edge.next;
            }
        }

        Graph rv = new Graph(nodes.size(), directed);

        for (int i = 0; i < nodes.size(); i++) {
            Node nNode = nodes.get(i);
            rv.setNode(i, nNode.nodeName, nNode.xCoordinate, nNode.yCoordinate);
        }

        int current = toNode;

        while (parent[current] != -1) {
            int p = parent[current];
            rv.addEdge(p, current);
            current = p;
        }

        return rv;
    }

    public Graph computeMST() {
        return null;

    }

    public class OutputEdge {

        int fromCoordinateX;
        int fromCoordinateY;
        int toCoordinateX;
        int toCoordinateY;
        double edgeWeight;
    }

    public double getTotalWeight() {
        Double total = 0.0;
        Iterator<Edge> iter = edges.iterator();
        while (iter.hasNext()) {
            Edge current = iter.next();
            while (null != current) {
                total += current.weight;
                current = current.next;
            } // while !null
        } // while hasNext
        // we've double counted all edges in a non-directed graph
        return (directed) ? total : total / 2.0;
    }

}

