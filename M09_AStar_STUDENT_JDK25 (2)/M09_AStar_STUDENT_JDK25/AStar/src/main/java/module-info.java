module edu.farmingdale.gerstl.astar {
    requires javafx.controls;
    requires javafx.fxml;
    requires io.github.classgraph;


    opens edu.farmingdale.gerstl.astar to javafx.fxml;
    exports edu.farmingdale.gerstl.astar;
}