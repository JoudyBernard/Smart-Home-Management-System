/*
 * Main class for the project.
 * The Main class initializes a management system with two chosen passwords,
 * and runs the system.
 */
package oopproject;

public class Main {

    public static void main(String[] args) {

        // Create default passwords
        String userPassword = "User1234";
        String adminPassword = "Admin1234";

        System.out.println("The default passwords are '" + adminPassword
                + "' for the admin, and '" + userPassword + "' for the user.");

        // Create the management system and run it
        ManagementSystem s = new ManagementSystem(adminPassword, userPassword);
        s.run();
    }
}
