package edu.farmingdale.gerstl.astar;

/**
 * Gerstl Test Infrastructure. (c) 2025, v1.4 David Gerstl, all rights reserved
 * for use in my CSC programming classes, Displays all classes that implement the
 * RunTest interface and allows the user to run them. Displays the results of
 * the run.
 * V1.4 IntelliJ Migration
 */
/**
 * This interface denotes classes that can run a test
 *
 * @author gerstl
 */
public interface RunTest {
    /**
     * Runs a test.
     *
     * @return the empty string for a successful test. A descriptive error
     * otherwise
     */
    String runTest();

    /**
     * Returns the display name of the test
     *
     * @return String representation of the test name, simple class name by
     * default.
     */
    default String getTestName() {
        // if they do not implement, use the class name
        return this.getClass().getSimpleName();
    }
}
