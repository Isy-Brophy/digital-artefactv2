package com.example;

import java.io.ByteArrayOutputStream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ModuleTest {

    // tests that the modules are set up correctly with the correct attributes
    @Test
    public void testModuleConstructor() {
        Module theModule = new Module("coding", "123");
        Assertions.assertEquals("coding", theModule.getModuleName());

        Assertions.assertEquals("123", theModule.getModuleCode());

    }

    // tests that you can add an assignment to a module
    @Test // TC-Module-01
    public void testAddAssignmnet() {
        // creates test module and assignment
        Module theModule = new Module("coding", "123");
        Assignment theAssignment = new Assignment("java project");
        // assigns the assignment to the module
        theModule.addAssignment(theAssignment);
        Assertions.assertEquals(1, theModule.getModuleAssignments().size()); // checks that the assignment has been
                                                                             // added to that module
        Assertions.assertEquals(theAssignment, theModule.getModuleAssignments().get(0)); // checks that the assignment
                                                                                         // is correctly added with the
                                                                                         // right attributes

    }

    // tests that the displayAssignment method handles when the user has no
    // assignnmets in a module
    @Test // TC-Module-02
    public void testDisplayAssignmentsNoAssignments() {
        Module theModule = new Module("coding", "123");
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section
        System.setOut(new java.io.PrintStream(output)); // sets whatever is outputted to be stored by the variable
                                                        // output

        try {
            theModule.displayAssignments();
            String result = output.toString();
            Assertions.assertTrue(result.contains("No assignments have been added"));
        } finally {
            // sets the system output back to the terminal
            System.setOut(origionalOutput);
        }
    }

    // tests that the displayAssignment method prints assignmnets in a module
    @Test // TC-Module-03
    public void testDisplayNotDoneAssignmentsNoAssignments() {
        Module theModule = new Module("coding", "123");
        Assignment theAssignment = new Assignment("java project");
        theAssignment.setDeadline("01/01/2028");
        theAssignment.setPriority("high");
        theModule.addAssignment(theAssignment);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section
        System.setOut(new java.io.PrintStream(output)); // sets whatever is outputted to be stored by the variable
                                                        // output

        try {
            theModule.displayAssignments();
            String result = output.toString();
            Assertions.assertTrue(result.contains("1. java project: \r\n" + "   Deadline: 01/01/2028\r\n"
                    + "   Priority: high\r\n" + "   Status: not started"));
        } finally {
            // sets the system output back to the terminal
            System.setOut(origionalOutput);
        }
    }

}
