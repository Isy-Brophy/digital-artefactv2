package com.example;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ManagerTest {
    @Test // TC-Manager -001
    public void testValidMenuInput() {

        String testInput = "1\n"; // this is a valid input that will be tested
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            Manager manager = new Manager();
            int result = manager.getMenuInput();
            // this checks that the input is equal to the expected output
            Assertions.assertEquals(1, result);

        } finally {
            System.setIn(origionalInput);
        }

    }

    @Test // TC-Manager-002
    public void testInvalidMenuInput() {

        String testInput = "100\n3\n"; // this is a invalid input that won't be accepted, so the user is prompted to
                                       // enter a valid input which is accepted
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            int result = manager.getMenuInput();
            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertEquals(3, result);
            Assertions.assertTrue(outputText.contains("Please enter a number between 1-9"));

        } finally {
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }

    }

    @Test // TC-Manager-002
    public void testInvalidBoundaryMenuInput() {

        String testInput = "0\n10\n4\n"; // testing the boundary invalid inputs, which shouldn't be accepted until the
                                         // user enters a valid input
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            int result = manager.getMenuInput();
            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertEquals(4, result);
            Assertions.assertTrue(outputText.contains("Please enter a number between 1-9"));

        } finally {
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }

    }

    @Test // TC-Manager-003
    public void testInvalidNonIntegerMenuInput() {

        String testInput = "abc\n3\n"; // testing the invalid non-integer input
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            int result = manager.getMenuInput();
            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertEquals(3, result);
            Assertions.assertTrue(outputText.contains("Please enter a valid number between 1-9"));

        } finally {
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }
    }

    @Test // TC-Manager-004
    public void testAddNewModule() {
        String testInput = "coding\n123\n"; // testing the invalid non-integer input
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            manager.addNewModule();
            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertEquals(1, manager.getModulesList().size());
            Assertions.assertTrue(outputText.contains("Module coding(123) has been added"));

        } finally {
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }

    }

    // tests that the it prints out the modules
    @Test // TC-Manager-005
    public void testDisplayAllModules() {
        String testInput = "coding\n123\n";
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));

            Manager manager = new Manager();
            manager.addNewModule();
            manager.displayAllModules();

            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertTrue(outputText.contains("1. coding (123)"));

        } finally {

            System.setOut(origionalOutput);
            System.setIn(origionalInput);
        }
    }

    // tests that it prints out the modules
    @Test // TC-Manager-006
    public void testDisplayAllModulesMultipleModules() {
        String testInput = "coding\n123\ndatabases\n124\nnetworks\n125\n";
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));

            Manager manager = new Manager();
            manager.addNewModule();
            manager.addNewModule();
            manager.addNewModule();
            manager.displayAllModules();

            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertTrue(outputText.contains("1. coding (123)"));
            Assertions.assertTrue(outputText.contains("2. databases (124)"));
            Assertions.assertTrue(outputText.contains("3. networks (125)"));

        } finally {

            System.setOut(origionalOutput);
            System.setIn(origionalInput);
        }
    }

    // test that the function is able to handle when a user calls this and there are
    // no modules tp print out
    @Test // TC-Manager-007
    public void testDisplayAllModulesNoModules() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setOut(new java.io.PrintStream(output));

            Manager manager = new Manager();
            manager.displayAllModules();

            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertTrue(outputText.contains("You have no modules, please add a module first"));

        } finally {

            System.setOut(origionalOutput);
        }
    }

    // test selectmodule using a valid input
    @Test // TC-Manager-008
    public void testSelectModule() {
        String testInput = "coding\n123\n2\n1\n";
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            Manager manager = new Manager();
            manager.addNewModule();
            Module result = manager.selectModule();
            // this checks that the input is equal to the expected output
            Assertions.assertEquals("coding", result.getModuleName());

        } finally {
            System.setIn(origionalInput);
        }
    }

    // test selectmodule using an invalid input
    @Test // TC-Manager-009
    public void testSelectModuleInvalidInput() {
        String testInput = "coding\n123\n2\n1\n";
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            manager.addNewModule();
            manager.selectModule();
            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertTrue(outputText.contains("Please choose a valid module number"));

        } finally {
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }
    }

    // test selectmodule using an invalid input
    @Test // TC-Manager-010
    public void testSelectModuleInvalidTypeInput() {
        String testInput = "coding\n123\nabc\n1\n";
        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            manager.addNewModule();
            manager.selectModule();
            String outputText = output.toString();
            // this checks that the input is equal to the expected output
            Assertions.assertTrue(outputText.contains("Please enter a valid number in integer format"));

        } finally {
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }
    }

    // tests that the selectModule() function can handle being called when the user
    // has no modules, and warn the user of this
    @Test // TC-Manager-011
    public void testSelectModuleNoModules() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section

        try {
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            manager.selectModule();
            String outputText = output.toString();
            Assertions.assertTrue(outputText.contains("There are no modules to select, please add one first"));

        } finally {
            System.setOut(origionalOutput);
        }
    }

    @Test // TC-Manager-012
    public void testAddNewAssignment() {

        String testInput = "1\ncoding\n123\n3\n1\njava project\n01/01/2028\nmedium\n8\n"; // tests menu option 1 is
                                                                                          // chosen then they create a
                                                                                          // module and then option 8 is
                                                                                          // chosen to close the program

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out; // stores the origional output section
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            System.setOut(new java.io.PrintStream(output)); // sets the system output to the output variable
            Main.main(new String[] {});
            String result = output.toString();
            Assertions.assertTrue(
                    result.contains("---Assignment: java project has been added to Module: coding(123)---"));
        } finally {
            // resets the inputs and outputs to the keyboard and terminal
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }
    }

    @Test // TC-Manager-013
    public void testdisplayAssignmentsInAModule() {
        String testInput = "1\ncoding\n123\n3\n1\njava project\n01/01/2028\nhigh\n4\n1\n8\n"; // the user had created a
                                                                                              // module and assignmnet,
                                                                                              // and then chooses menu
                                                                                              // option 4 and the module
                                                                                              // to see its assignmnets

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            System.setOut(new java.io.PrintStream(output)); // sets the system output to the output variable
            Main.main(new String[] {});
            String result = output.toString();
            // checks that it prints out all the correct attributes
            Assertions.assertTrue(result.contains("java project"));
            Assertions.assertTrue(result.contains("Deadline: 01/01/2028"));
            Assertions.assertTrue(result.contains("Priority: high"));
            Assertions.assertTrue(result.contains("Status: not started"));

        } finally {
            // resets the inputs and outputs to the keyboard and terminal
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }
    }

    @Test // TC-Manager-014
    public void testdisplayAssignmentsInAModuleNoModules() {
        String testInput = "4\n8\n"; // choses menu option 4 and then 8 to close the program

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes())); // sets the system input to the testInput
            System.setOut(new java.io.PrintStream(output)); // sets the system output to the output variable
            Main.main(new String[] {});
            String result = output.toString();
            Assertions.assertTrue(result.contains("There are no modules to select, please add one first"));

        } finally {
            // resets the inputs and outputs to the keyboard and terminal
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }
    }

    @Test // TC-Manaer-015
    public void testDisplayAllAssignment() {
        String testInput = "coding\n123\n1\njava project\n01/01/2028\nhigh\n1\npython project\n02/01/2028\nmedium\n";

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        java.io.InputStream origionalInput = System.in;

        try {
            System.setOut(new java.io.PrintStream(output)); // sets the system output to the output variable
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            Manager manager = new Manager();
            manager.addNewModule();
            manager.addNewAssignment();
            manager.addNewAssignment();
            manager.displayAllAssignments();
            String result = output.toString();
            Assertions.assertTrue(result.contains("1. java project:"));
            Assertions.assertTrue(result.contains("Deadline: 01/01/2028"));
            Assertions.assertTrue(result.contains("Priority: high"));
            Assertions.assertTrue(result.contains("Status: not started"));
            Assertions.assertTrue(result.contains("2. python project:"));
            Assertions.assertTrue(result.contains("Deadline: 02/01/2028"));
            Assertions.assertTrue(result.contains("Priority: medium"));

        } finally {
            // resets the inputs and outputs to the keyboard and terminal
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }

    }

    @Test // TC-Manager-016
    public void testDisplayAllAssignmentNoAssignments() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        try {
            System.setOut(new java.io.PrintStream(output)); // sets the system output to the output variable
            Manager manager = new Manager();
            manager.displayAllAssignments();
            String result = output.toString();
            Assertions.assertTrue(result.contains(
                    "You don't have any modules or assignments, please add a module first and add your assignments"));

        } finally {
            System.setOut(origionalOutput);
        }

    }

    @Test // TC-Manager-017
    public void testSelectAssignment() {
        String testInput = "1\n";

        java.io.InputStream origionalInput = System.in;

        try {

            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            Manager manager = new Manager();
            // create module
            Module chosenModule = new Module("coding", "123");
            // create assignment and set all the attributes
            Assignment theAssignment = new Assignment("java project");
            theAssignment.setDeadline("01/01/2028");
            theAssignment.setPriority("high");
            chosenModule.addAssignment(theAssignment);

            Assignment selectedAssignment = manager.selectAssignment(chosenModule);
            Assertions.assertEquals(theAssignment, selectedAssignment);

        } finally {

            System.setIn(origionalInput);
        }
    }

    @Test // TC-Manager-018
    public void testSelectAssignmentNoAssignemnts() {

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;

        try {
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            // create module
            Module chosenModule = new Module("coding", "123");

            Assignment selectedAssignment = manager.selectAssignment(chosenModule);
            String result = output.toString();
            Assertions.assertTrue(result.contains("There are no assignments in this module"));

        } finally {

            System.setOut(origionalOutput);
        }
    }

    // tests that selectAssignment can handle non integer inputs
    @Test // TC-Manager-019
    public void testSelectAssignmentNonIntegerInput() {
        String testInput = "abc\n1\n";

        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;

        try {

            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            // create module
            Module chosenModule = new Module("coding", "123");
            // create assignment and set all the attributes
            Assignment theAssignment = new Assignment("java project");
            theAssignment.setDeadline("01/01/2028");
            theAssignment.setPriority("high");
            chosenModule.addAssignment(theAssignment);

            Assignment selectedAssignment = manager.selectAssignment(chosenModule);
            String result = output.toString();
            Assertions.assertTrue(result.contains("Please enter a valid integer"));

        } finally {
            System.setOut(origionalOutput);
            System.setIn(origionalInput);
        }
    }

    // tests that selectAssignment can handle an invalid input
    @Test // TC-Manager-020
    public void testSelectAssignmentInvalidInput() {
        String testInput = "100\n1\n";

        java.io.InputStream origionalInput = System.in;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;

        try {

            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            // create module
            Module chosenModule = new Module("coding", "123");
            // create assignment and set all the attributes
            Assignment theAssignment = new Assignment("java project");
            theAssignment.setDeadline("01/01/2028");
            theAssignment.setPriority("high");
            chosenModule.addAssignment(theAssignment);

            Assignment selectedAssignment = manager.selectAssignment(chosenModule);
            String result = output.toString();
            Assertions.assertTrue(result.contains("Please choose a number corresponding to an assignment"));

        } finally {
            System.setOut(origionalOutput);
            System.setIn(origionalInput);
        }
    }

    // tests that the updateStatus() method correctly updates the status of an
    // assignment if a valid status is entered
    @Test // TC-Manager-021
    public void updateStatusValidInput() {

        String testInput = "coding\n123\n1\njava project\n01/01/2028\nhigh\n1\n1\nneeds review\n";

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            manager.addNewModule();
            manager.addNewAssignment();
            manager.updateStatus();
            manager.displayAllAssignments();
            String result = output.toString();
            Assertions.assertTrue(result.contains("Choose the module that contains the assignment you want to update"));
            Assertions.assertTrue(result.contains("updated sucessfully---"));
            Assertions.assertTrue(result.contains("Status: needs review"));

        } finally {
            // resets the inputs and outputs to the keyboard and terminal
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }

    }

    // tests that updateStatus() deals with invalid status inputs
    @Test // TC-Manager-022
    public void updateStatusInvalidInput() {

        String testInput = "coding\n123\n1\njava project\n01/01/2028\nhigh\n1\n1\nreview\nneeds review\n";

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            manager.addNewModule();
            manager.addNewAssignment();
            manager.updateStatus();
            String result = output.toString();
            Assertions.assertTrue(result
                    .contains("Please choose a valid status? in progress/needs review/need assistance/completed: "));

        } finally {
            // resets the inputs and outputs to the keyboard and terminal
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }

    }

    @Test // TC-Manager-023
    public void testviewUncompletedAssignmentsNoModules() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        try {
            System.setOut(new java.io.PrintStream(output)); // sets the system output to the output variable
            Manager manager = new Manager();
            manager.viewUncompletedAssigments();
            String result = output.toString();
            Assertions.assertTrue(result.contains(
                    "You don't have any modules and assignments, please add a module first and add your assignments"));

        } finally {
            System.setOut(origionalOutput);
        }
    }

    @Test // TC-Manager-024
    public void testviewUncompletedAssignmentsNoAssignments() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        try {
            System.setOut(new java.io.PrintStream(output)); // sets the system output to the output variable
            Manager manager = new Manager();
            manager.viewUncompletedAssigments();
            String result = output.toString();
            Assertions.assertTrue(result.contains("You have no current assignments"));
        } finally {
            System.setOut(origionalOutput);
        }

    }

    @Test // TC-Manager-025
    public void testviewUncompletedAssignments() {

        String testInput = "coding\n123\n1\njava project\n01/01/2028\nhigh\n1\npython project\n02/01/2028\nmedium\n1\n1\ncompleted\n";

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        java.io.PrintStream origionalOutput = System.out;
        java.io.InputStream origionalInput = System.in;

        try {
            System.setIn(new ByteArrayInputStream(testInput.getBytes()));
            System.setOut(new java.io.PrintStream(output));
            Manager manager = new Manager();
            manager.addNewModule();
            manager.addNewAssignment();
            manager.addNewAssignment();
            manager.updateStatus();
            manager.viewUncompletedAssigments();
            String result = output.toString();
            Assertions.assertTrue(result.contains("Module: coding (123)\n" + "2. python project: \n"
                    + "   Deadline: 02/01/2028\n" + "   Priority: medium\n" + "   Status: not started"));

        } finally {
            // resets the inputs and outputs to the keyboard and terminal
            System.setIn(origionalInput);
            System.setOut(origionalOutput);
        }

    }
}
