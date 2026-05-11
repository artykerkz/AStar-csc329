package edu.farmingdale.gerstl.astar;
/**
 * Gerstl Test Infrastructure. (c) 2025, v1.4 David Gerstl, all rights reserved
 * for use in my CSC programming classes, Displays all classes that implement the
 * RunTest interface and allows the user to run them. Displays the results of
 * the run.
 * V1.4 IntelliJ Migration
 */


public class ShortAStarTest implements RunTest {

    public String runTest() {
        // see the assignment for the graph image
        var theGraph = new Graph(16, true);
        theGraph.setNode(0, "node 0", 20, 60); // source
        theGraph.setNode(1, "node 1", 20, 70);
        theGraph.setNode(2, "node 2", 50, 75);
        theGraph.setNode(3, "node 3", 70, 60);
        theGraph.setNode(4, "node 4", 60, 20); // dest
        theGraph.setNode(5, "node 5", 20, 10);
        theGraph.setNode(6, "node 6", 10, 30);
        theGraph.setNode(7, "node 7", 20, 50);
        theGraph.setNode(8, "node 8", 40, 60);
        theGraph.setNode(9, "node 9", 30, 50);
        theGraph.setNode(10, "node 10", 45, 55);
        theGraph.setNode(11, "node 11", 35, 40);
        theGraph.setNode(12, "node 12", 50, 40);
        theGraph.setNode(13, "node 13", 40, 30);
        theGraph.setNode(14, "node 14", 55, 30);
        theGraph.setNode(15, "node 15", 50, 20);
        // for this simple graph, all edges are 1.0
        Boolean status = theGraph.addEdge(20, 60, 20, 70);
        status &= theGraph.addEdge(1, 2); // 20,70 to 50,75
        status &= theGraph.addEdge(2, 3); // 50,75 to 70,60
        status &= theGraph.addEdge(70, 60, 60, 20);
        status &= theGraph.addEdge(20, 60, 20, 50);
        status &= theGraph.addEdge(20, 50, 10, 30);
        status &= theGraph.addEdge(10, 30, 20, 10);
        status &= theGraph.addEdge(20, 10, 60, 20);
        status &= theGraph.addEdge(20, 70, 40, 60);
        status &= theGraph.addEdge(40, 60, 30, 50);
        status &= theGraph.addEdge(30, 50, 45, 55);
        status &= theGraph.addEdge(45, 55, 35, 40);
        status &= theGraph.addEdge(35, 40, 50, 40);
        status &= theGraph.addEdge(50, 40, 40, 30);
        status &= theGraph.addEdge(40, 30, 55, 30);
        status &= theGraph.addEdge(55, 30, 50, 20);
        status &= theGraph.addEdge(50, 20, 60, 20);
        if (!status) {
            return "Failed at A0001";
        }
        // Now do something with the graph
        Graph solnGraph = theGraph.computeAStar(0, 4);
        if (Math.abs((10 + 22 + 22 + 41) - solnGraph.getTotalWeight()) < 0.1) {
            System.err.println("Length is wrong. Computed as " + solnGraph.getTotalWeight());
            System.err.println("Should be " + (10 + 22 + 22 + 41));
            return "Failed at A0002";
        }
        // now check each edge. First the edges we should have

        Double edgeWeight = solnGraph.getEdge(20, 60, 20, 50);
        if (null == edgeWeight || 10.0 != edgeWeight) {
            return "Failed at A0003";
        }
        edgeWeight = solnGraph.getEdge(20, 50, 10, 30);
        if (null == edgeWeight || !(22.0 < edgeWeight && 23 > edgeWeight)) {
            return "Failed at A0004";
        }
        edgeWeight = solnGraph.getEdge(10, 30, 20, 10);
        if (null == edgeWeight || !(22.0 < edgeWeight && 23 > edgeWeight)) {
            System.err.print("EW is " + edgeWeight);
            return "Failed at A0005";
        }
        edgeWeight = solnGraph.getEdge(20, 10, 60, 20);
        if (null == edgeWeight || !(41.0 < edgeWeight && 42 > edgeWeight)) {
            System.err.print("EW is " + edgeWeight);
            return "Failed at A0006";
        }
        // now check the missing ones
        edgeWeight = solnGraph.getEdge(20, 60, 20, 70);
        if (null != edgeWeight) {
            return "Failed at A0007";
        }
        edgeWeight = solnGraph.getEdge(20, 70, 50, 75);
        if (null != edgeWeight) {
            return "Failed at A0008";
        }
        edgeWeight = solnGraph.getEdge(50, 75, 70, 60);
        if (null != edgeWeight) {
            return "Failed at A0009";
        }
        edgeWeight = solnGraph.getEdge(70, 60, 60, 20);
        if (null != edgeWeight) {
            return "Failed at A0010";
        }
        edgeWeight = solnGraph.getEdge(20, 70, 40, 60);
        if (null != edgeWeight) {
            return "Failed at A0011";
        }
        edgeWeight = solnGraph.getEdge(40, 60, 30, 50);
        if (null != edgeWeight) {
            return "Failed at A0012";
        }
        edgeWeight = solnGraph.getEdge(30, 50, 45, 55);
        if (null != edgeWeight) {
            return "Failed at A0013";
        }
        edgeWeight = solnGraph.getEdge(45, 55, 35, 40);
        if (null != edgeWeight) {
            return "Failed at A0014";
        }
        edgeWeight = solnGraph.getEdge(35, 40, 50, 40);
        if (null != edgeWeight) {
            return "Failed at A0015";
        }
        edgeWeight = solnGraph.getEdge(50, 40, 40, 30);
        if (null != edgeWeight) {
            return "Failed at A0016";
        }
        edgeWeight = solnGraph.getEdge(40, 30, 55, 30);
        if (null != edgeWeight) {
            return "Failed at A0017";
        }
        edgeWeight = solnGraph.getEdge(55, 30, 50, 20);
        if (null != edgeWeight) {
            return "Failed at A0018";
        }
        edgeWeight = solnGraph.getEdge(50, 20, 60, 20);
        if (null != edgeWeight) {
            return "Failed at A0019";
        }
        return "";
    }

}

