package com.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class Assignment extends NamedObject {
    // private means these attributes can only be accessed within the class and not
    // by any other classes

    private String deadline;
    private String priority;
    private String status;
    private Boolean done;

    public Assignment(String title) {
        super(title);
        this.status = "not started";
        this.done = false;

    }

    public String getTitle() {
        return getName();
    }

    public String getDeadline() {
        return deadline;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public Boolean getDone() {
        return done;
    }

    public void setDeadline(String theDeadline) {
        this.deadline = theDeadline;
    }

    public void setPriority(String thePriority) {
        this.priority = thePriority;
    }

    public boolean isDateValid(String deadlineDate) {

        String dateFormat = "dd/MM/uuuu"; // sets the allowed format - the uuuu means that it accounts for leap years
                                          // and months having differet amounts of days
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(dateFormat)
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate currentDate = LocalDate.now();

        try { // allows for the user to enter a date that could cause an error ut insteda of
              // crashing a program, it handles the error and allows it to continue
            LocalDate date = LocalDate.parse(deadlineDate, dateFormatter);
            if (date.isBefore(currentDate)) {
                System.out.println(
                        "The date cannot be in the past, enter the assignment deadline in the format dd/mm/yyyy ");
                return false;
            } else {
                this.setDeadline(deadlineDate);
                return true;
            }
        } catch (Exception e) { // only trigger when its in the wrong format
            System.out.println("Invalid date format, enter the assignment deadline in the format dd/mm/yyyy");
            return false;
        }
    }

    public boolean setStatus(String newStatus) {
        if (newStatus.equalsIgnoreCase("in progress") || newStatus.equalsIgnoreCase("needs review")
                || newStatus.equalsIgnoreCase("need assistance") || newStatus.equalsIgnoreCase("completed")
                || newStatus.equalsIgnoreCase("missed deadline")) {
            this.status = newStatus;
            return true;
        } else {
            return false;
        }
    }

    public void setDone() { // this checks if the assignment has been ocmpleted or the dadline is passed
                            // and updates the completed attribute
        String dateFormat = "dd/MM/uuuu"; // sets the allowed format
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(dateFormat)
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate currentDate = LocalDate.now();
        LocalDate deadlineDate = LocalDate.parse(this.deadline, dateFormatter);
        if (this.status.equalsIgnoreCase("completed")) {
            this.done = true;
        } else if (currentDate.isAfter(deadlineDate)) { // if the current date is after the deadline and the status
                                                        // isn't completed, the status is updated
            this.status = "missed deadline";
            this.done = true;
        } else {
            this.done = false;

        }
    }

    public boolean isPriorityValid(String newPriority) {
        if (newPriority.equalsIgnoreCase("high") || newPriority.equalsIgnoreCase("medium")
                || newPriority.equalsIgnoreCase("low")) {
            this.setPriority(newPriority);
            return true;
        } else {
            System.out.println("Invalid priority, please enter one of the following : high, medium, low");
            return false;
        }
    }

}
