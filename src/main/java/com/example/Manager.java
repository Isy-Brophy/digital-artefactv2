package com.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Manager {
    private Scanner scanner;
    private ArrayList<Module> modulesList;

    public Manager() {
        this.scanner = new Scanner(System.in);
        this.modulesList = new ArrayList<>();
    }

    public int getMenuInput() {
        // this loops until a valid input is given
        while (true) {
            // this handles the user entering a non integer
            try {
                // takles in the users input
                int input = this.scanner.nextInt();
                this.scanner.nextLine();

                // checks if the users input is valid - it must be between 1 and 8
                while (input <= 0 || input >= 10) {
                    System.out.println("Please enter a number between 1-9");
                    input = this.scanner.nextInt();
                    this.scanner.nextLine();
                }
                return input;

            } catch (Exception e) {
                System.out.println("Please enter a valid number between 1-9");
                this.scanner.nextLine();
            }

        }
    }

    public void addNewModule() {
        // creates an instance of the module class and adds it to the moduleList
        System.out.println("Please enter the module name: ");
        String moduleName = this.scanner.nextLine();
        System.out.println("Please enter the module code: ");
        String moduleCode = this.scanner.nextLine();
        Module newModule = new Module(moduleName, moduleCode);
        this.modulesList.add(newModule);
        System.out.println("");
        System.out.println("---Module " + moduleName + "(" + moduleCode + ") has been added---");

        System.out.println(" ");
    }

    public void displayAllModules() { // prints out all the modules and their module code
        if (this.modulesList.isEmpty()) {
            System.out.println("You have no modules, please add a module first");
        } else {
            System.out.println("Modules:");
            for (int i = 0; i < this.modulesList.size(); i++) {
                Module theModule = this.modulesList.get(i);
                System.out.println((i + 1) + ". " + theModule.getModuleName() + " (" + theModule.getModuleCode() + ")");
            }

        }

    }

    public Module selectModule() { // allows the user to select a module
        if (this.modulesList.isEmpty()) {
            System.out.println("There are no modules to select, please add one first");
            return null;
        } else {
            Module chosenModule = null;
            while (chosenModule == null) {
                try { // allows for the code to handle the user entering a non integer
                    displayAllModules();
                    System.out.println("--------------------------------------------");
                    System.out.print("Select a module: ");
                    int choose = this.scanner.nextInt();
                    this.scanner.nextLine();
                    // ensures the user chooses a valid number
                    while (choose <= 0 || choose > this.modulesList.size()) {
                        System.out.println("Please choose a valid module number: ");
                        choose = this.scanner.nextInt();
                        this.scanner.nextLine();
                    }

                    chosenModule = this.modulesList.get(choose - 1);
                } catch (Exception e) {
                    System.out.println("Please enter a valid number in integer format: ");
                    this.scanner.nextLine();
                }
            }
            return chosenModule;

        }
    }

    public void addNewAssignment() {
        // creates an instance of the assignment class and adds it to the attribute
        // moduleAssignments which is a list that contains all of the assignments for
        // that module
        Module chosenModule = selectModule();
        if (chosenModule != null) {
            System.out.println("");
            System.out.print("Enter your assignment title: ");
            String theTitle = this.scanner.nextLine();
            Assignment newAssignment = new Assignment(theTitle);

            // adds the assignment to the chosen module's assignment list
            chosenModule.addAssignment(newAssignment);

            System.out.print("Enter the assignment deadline in the format dd/mm/yyyy : ");

            String theDeadline;

            // ensures that the user can only enter a valid date
            do {
                theDeadline = this.scanner.nextLine();
            } while (newAssignment.isDateValid(theDeadline) != true);

            System.out.print("Enter the priority: high/medium/low: ");
            String thePriority;

            // ensures that the user can only enter a valid priority
            do {
                thePriority = this.scanner.nextLine();
            } while (newAssignment.isPriorityValid(thePriority) != true);
            System.out.println("");
            System.out
                    .println("---Assignment: " + theTitle + " has been added to Module: " + chosenModule.getModuleName()
                            + "(" + chosenModule.getModuleCode() + ")---");

            System.out.println(" ");

        }
    }

    public void displayAssignmentsInAModule() {
        Module chosenModule = selectModule();
        if (chosenModule != null) {
            chosenModule.displayAssignments();
        }
    }

    public void displayAllAssignments() {
        if (this.modulesList.isEmpty()) {
            System.out.println(
                    "You don't have any modules or assignments, please add a module first and add your assignments");
        } else {
            for (int i = 0; i < this.modulesList.size(); i++) {
                Module theModule = this.modulesList.get(i);
                System.out.println("Module: " + theModule.getModuleName() + " (" + theModule.getModuleCode() + ")");
                theModule.displayAssignments();
                System.out.println("");
            }
        }
    }

    public Assignment selectAssignment(Module chosenModule) { // allows the user to select an assignment in a module
        if (chosenModule.getModuleAssignments().isEmpty()) {
            System.out.println("There are no assignments in this module");
            return null;
        } else {

            chosenModule.displayAssignments();
            Assignment chosenAssignment = null;
            while (chosenAssignment == null) {
                try { // allows for the code to handle the user entering a upon integer
                    System.out.println("--------------------------------------------");
                    System.out.println("select an assignment: ");
                    int num = this.scanner.nextInt();
                    this.scanner.nextLine();

                    // ensures the user chooses a valid number
                    while (num <= 0 || num > (chosenModule.getModuleAssignments().size())) {
                        System.out.print("Please choose a number corresponding to an assignment: ");
                        num = this.scanner.nextInt();
                        this.scanner.nextLine();
                    }
                    chosenAssignment = chosenModule.getModuleAssignments().get(num - 1);
                } catch (Exception e) {
                    System.out.print("Please enter a valid integer: ");
                    this.scanner.nextLine();
                }
            }
            return chosenAssignment;
        }
    }

    public ArrayList<Module> getModulesList() {
        return this.modulesList;
    }

    public void updateStatus() {
        System.out.println("Choose the module that contains the assignment you want to update");
        // allows the user to choose a module
        Module chosenModule = selectModule();

        if (chosenModule != null) {
            // allows the user to choose an assignment in the chosen module
            Assignment chosenAssignment = selectAssignment(chosenModule);
            if (chosenAssignment != null) {
                System.out.print("Select an assignment that you want to update the status of");

                System.out.print(
                        "What would you like to change the status to? in progress/needs review/need assistance/completed: ");
                String newStatus = this.scanner.nextLine();

                // ensures that the user chooses a valid status
                while (chosenAssignment.setStatus(newStatus) != true) {
                    System.out.print(
                            "Please choose a valid status? in progress/needs review/need assistance/completed: ");
                    newStatus = this.scanner.nextLine();
                }
                System.out.println("---" + chosenAssignment.getTitle() + " updated sucessfully---");

            }

        }
    }

    public boolean hasAssignments(Module theModule) { // checks that the module has at least one assignment
        return !theModule.getModuleAssignments().isEmpty();
    }

    public void viewUncompletedAssigments() {
        if (this.modulesList.isEmpty()) {
            System.out.println(
                    "You don't have any modules and assignments, please add a module first and add your assignments");
        } else {
            for (int i = 0; i < this.modulesList.size(); i++) {
                Module theModule = this.modulesList.get(i);
                if (hasAssignments(theModule)) {
                    System.out.println("Module: " + theModule.getModuleName() + " (" + theModule.getModuleCode() + ")");
                    theModule.displayNotDoneAssignments();
                } else {
                    System.out.println("You have no current assignments");
                }

            }
        }
    }

    private int priorityOrder(String priority) {
        if (priority.equals("high")) {
            return 1;
        } else if (priority.equals("medium")) {
            return 2;
        } else if (priority.equals("low")) {
            return 3;
        }
        return 4;
    }

    public void displayAssignmentsByPriorityAndDeadline() {
        String dateFormat = "dd/MM/uuuu"; // sets the allowed format - the uuuu means that it accounts for leap years
                                          // and months having differet amounts of days
        ArrayList<Assignment> assignments = new ArrayList<>();
        for (Module module : this.modulesList) {
            for (Assignment assignment : module.getModuleAssignments()) {
                // checking whether the status is "completed"
                boolean statusIsCompleted = "completed".equalsIgnoreCase(assignment.getStatus());
                // adds the assignment to the assignments list if its not marked as done or has
                // the status "completed"
                if (!Boolean.TRUE.equals(assignment.getDone()) && !statusIsCompleted) {
                    assignments.add(assignment);
                }
            }
        }
        assignments.sort(Comparator.comparingInt((Assignment assignment) -> priorityOrder(assignment.getPriority())));

        if (assignments.isEmpty()) {
            System.out.println("there are no uncompleted assignments");
        } else {
            for (int i = 0; i < assignments.size(); i++) {
                Assignment assignment = assignments.get(i);
                System.out.println((i + 1) + ". " + assignment.getTitle() + ": ");
                System.out.println("   Deadline: " + assignment.getDeadline());
                System.out.println("   Priority: " + assignment.getPriority());
                System.out.println("   Status: " + assignment.getStatus());
            }
        }

    }

}
