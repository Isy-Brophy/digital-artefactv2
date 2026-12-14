package com.example;

public class Main {

    public static void main(String[] args) {
        Manager manager = new Manager();

        boolean run = true;

        // main menu loop
        while (run == true) {

            try { // allows for the code to handle non integer inputs
                Thread.sleep(800);
                System.out.println("===========================================");
                System.out.println(" STUDENT ASSIGNMENT MANAGER");
                System.out.println("===========================================");
                System.out.println("");
                System.out.println("Please select an option:");
                System.out.println("1. Add a new module");
                System.out.println("2. View your modules");
                System.out.println("3. Add a new assignment");
                System.out.println("4. View all assignments in a module");
                System.out.println("5. View all assignments ordered by module");
                System.out.println("6. Update an assignment status");
                System.out.println("7. View current assignments");
                System.out.println("8. View all assignments ordrered by priority");
                System.out.println("9. Exit");
                System.out.println("");
                System.out.println("--------------------------------------------");
                System.out.print("Choose an option (1-9):");

                int input = manager.getMenuInput();
                System.out.println("");

                // handles the user choosing an option
                switch (input) {
                    case 1: // allows the user to add a new module
                        // creates an instance of the module class and adds it to the moduleList
                        manager.addNewModule();
                        break;

                    case 2: // displays all modules
                        manager.displayAllModules();
                        break;

                    case 3: // adds a new assignment to a module
                        manager.addNewAssignment();
                        break;

                    case 4: // displays all the assignments in a chosen module
                        manager.displayAssignmentsInAModule();
                        break;

                    case 5: // displays all of the assignments in all modules
                        manager.displayAllAssignments();
                        break;

                    case 6: // updates the status of a chosen assignment
                        manager.updateStatus();
                        break;

                    case 7: // view all assignments that have not yet been completed/ are before their
                            // deadline
                        manager.viewUncompletedAssigments();
                        break;

                    case 8: // displays all assignments in priority order
                        manager.displayAssignmentsByPriorityAndDeadline();
                        break;

                    case 9: // close the program
                        System.out.println("Shutting down the program, goodbye");
                        run = false;
                        break;

                }
            } catch (Exception e) {
                System.out.println("there has been an error");
                break;
            }
        }
    }
}
