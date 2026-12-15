# Student Assignment Manager

This is a java application for students used to organise modules and track assignments. Users can create modules, add assignments with deadlines and priorities and update assignment statuses

## Requirements

- Java 8 or later
- Maven
- Libraries: LocalDate, DateTimeFormatter, ResolverStyle, Comparator;

### Installation

Clone the repository loaclly:
git clone https://github.com/Isy-Brophy/digital-artefactv2.git

Compile the application:
mvn compile

Run the project:
java -cp target/classes com.example.Main

To test:
mvn test

##### Example usage

Use the menu to manage modules and assignments:

1. The user selects menu option 1 to add a module and enters its name and code
2. The user selects menu option 3 to add an assignment and enters its title, deadline (in the format dd/mm/yyyy) and priority (high/medum/low)
3. The user chooses menu option 5 to see all their assignments
4. The user wants to update the status of an assignment so chooses menu option 6 and enters the new status (in progress/needs review/need assistance/completed/missed deadline)
5. The user wants to see what assignment is the highest priority so chooses menu option 8
6. The user chooses menu option 9 to exit the program
