/*
 * Class responsible of main operations in the smart home management system.
 */
package oopproject;

import java.util.*;

public class ManagementSystem {

    private String adminPassword; // the password for an admin
    private String userPassword; // the password for a normal user
    private ArrayList<Room> rooms; // all rooms in the system
    private double maxAllowedPower; // maximum allowed power consumption
    private boolean day; // true for day time and false for night time

    // Devices in these ArrayLists are on standby mode
    private ArrayList<Device> waitingListDay; // devices waiting for day == true
    private ArrayList<Device> waitingListPower; // devices waiting for power

    // Power modes (maxAllowedPower can't be other than one of these values)
    public static final int LOW = 1000;
    public static final int NORMAL = 4000; // default
    public static final int HIGH = 10000;

    // Constructor
    /**
     * Initialize the system with the given admin password and user password
     */
    public ManagementSystem(String adminPassword, String userPassword) {
        setAdminPassword(adminPassword);
        setUserPassword(userPassword);
        rooms = new ArrayList<Room>();
        waitingListDay = new ArrayList<Device>();
        waitingListPower = new ArrayList<Device>();
        setMaxAllowedPower(NORMAL); // normal is the default
    }

    // Setters
    /**
     * Sets admin password if entered password satisfies these conditions: It
     * must include at least 8 characters with at least one upper case
     * character, one lower case character and one digit.
     */
    private void setAdminPassword(String adminPassword) {
        if (isValid(adminPassword)) {
            this.adminPassword = adminPassword;
        }
    }

    /**
     * Sets user password if entered password satisfies these conditions: It
     * must include at least 8 characters with at least one upper case
     * character, one lower case character and one digit.
     */
    private void setUserPassword(String userPassword) {
        if (isValid(userPassword)) {
            this.userPassword = userPassword;
        }
    }

    /**
     * Checks if the given password includes at least 8 characters with at least
     * one upper case character, one lower case character and one digit.
     */
    public static boolean isValid(String password) {
        if (password.length() < 8) {
            //the password is less than 8 characters therefore its invalid
            return false;
        }
        char c;
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        for (int i = 0; i < password.length(); i++) {
            c = password.charAt(i);//assigning the character at index i in c
            if (Character.isLowerCase(c)) {
                //the character is lowercase
                hasLower = true;
            } else if (Character.isUpperCase(c)) {
                //the character is upperCase
                hasUpper = true;
            } else if (Character.isDigit(c)) {
                // the character is a digit
                hasDigit = true;
            }
        }
        return hasLower && hasUpper && hasDigit;
        //if all conditions are met will return true;
    }

    /**
     * Sets max allowed to given value if it is accepted. Does nothing otherwise
     */
    private void setMaxAllowedPower(int maxAllowedPower) {
        if (maxAllowedPower == LOW || maxAllowedPower == NORMAL
                || maxAllowedPower == HIGH) {
            this.maxAllowedPower = maxAllowedPower;
        }
    }

    /**
     * Change the admin password if the given password is acceptable
     */
    public boolean changeAdminPassword(String adminPassword) {
        if (isValid(adminPassword)) {//checking the validity of the password
            //the password is valid, set it & return true
            this.adminPassword = adminPassword;
            return true;
        }
        //the password is invalid
        return false;
    }

    /**
     * Change the user password if the given password is acceptable
     */
    public boolean changeUserPassword(String userPassword) {
        if (isValid(userPassword)) {//checking the validity of the password
            //the password is valid, set it & return true
            this.userPassword = userPassword;
            return true;
        }
        return false;
    }

    /**
     * Displays a brief summary of all rooms in the house
     */
    public void displaySummaryAllRooms() {
        //loop that goes around each room in the array rooms
        if (rooms.isEmpty()) {
            System.out.println("The system has no rooms yet");
        } else {
            for (Room room : rooms) {
                //Prints the summary of each room
                System.out.println("\n" + room.toBriefString());
            }
        }
    }

    /**
     * Displays the details of the given room if it is in the system
     */
    public void displayDetailsOneRoom(Room r) {
        boolean found = false;
        //loop that goes around each room in the array rooms
        for (Room room : rooms) {
            //searching for the room in the array rooms
            if (room.equals(r)) {
                //room is found,setting found to true,printing the details
                found = true;
                System.out.println(room.toString());
                break;
            }
        }
        if (!found) {
            System.out.println("Could not find room");
        }
    }

    /**
     * Displays the details of the room with the same code as the one given if
     * it is in the system
     */
    public void displayDetailsOneRoom(String roomCode) {
        boolean found = false;
        //loop that goes around each room in the array rooms
        for (Room room : rooms) {
            //searching for the room code in the array rooms
            if (room.getCode().equals(roomCode)) {
                //room code is found,setting found to true,printing the details
                found = true;
                System.out.println(room.toString());
                break;
            }
        }
        if (!found) {
            System.out.println("Could not find room");
        }
    }

    /**
     * Adds room to the management system if the room is not already in the
     * system. Returns true if successful, false otherwise.
     */
    public boolean addRoom(Room r) {
        if (searchRoomByCode(r.getCode()) == null) {
            // Room is not in the system, add it to the system and return true
            rooms.add(r);
            return true;
        }
        return false;

    }

    /**
     * Adds given device to the given room if the room is in the system and the
     * device is not in any room in the system
     */
    public boolean addDevice(Device d, Room r) {
        if (searchDeviceById(d.getId()) != null) {
            // device is already in the system
            return false;
        }
        for (Room room : rooms) {
            if (room.equals(r)) {
                // Found room in the system, try adding the device
                return room.addDevice(d);
            }
        }
        // Room is not in the system, return false
        return false;
    }

    /**
     * Adds given device to the room with the given room code if the room is in
     * the system and the device is not in any room in the system
     */
    public boolean addDevice(Device d, String roomCode) {
        if (searchDeviceById(d.getId()) != null) {
            // device is already in the system
            return false;
        }
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                // Found room in the system, try adding the device
                return room.addDevice(d);
            }
        }
        // Room is not in the system, return false
        return false;
    }

    /**
     * Remove given room from the management system. Returns true if successful,
     * false otherwise
     */
    public boolean removeRoom(Room r) {
        Room room = searchRoomByCode(r.getCode());
        if (room != null) {
            // Found the room
            rooms.remove(room);
            return true;
        }
        // Room is not in the system, return false
        return false;
    }

    /**
     * Remove room with the given room code from the management system. Returns
     * true if successful, false otherwise
     */
    public boolean removeRoom(String roomCode) {
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                // Found room in the system, remove it and return true
                rooms.remove(room);
                return true;
            }
        }
        // Room is not in the system, return false
        return false;
    }

    /**
     * Removes the given device from the given room. Returns true if removal is
     * successful, false otherwise (if device was not found or if the room was
     * not found)
     */
    public boolean removeDevice(Device d, Room r) {
        for (Room room : rooms) {
            if (room.equals(r)) {
                // Found room, try removing device
                return room.removeDevice(d);
            }
        }
        // Room not found, return false
        return false;
    }

    /**
     * Removes the given device from the room with the given room code. Returns
     * true if removal is successful, false otherwise (if device was not found
     * or if the room was not found)
     */
    public boolean removeDevice(Device d, String roomCode) {
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                // Found room, try removing device
                return room.removeDevice(d);
            }
        }
        // Room not found, return false
        return false;
    }

    /**
     * Removes the given device from the room with the given room code. Returns
     * true if removal is successful, false otherwise (if device was not found
     * or if the room was not found)
     */
    public boolean removeDevice(int deviceId, String roomCode) {
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                // Found room, try removing device
                return room.removeDevice(deviceId);
            }
        }
        // Room not found, return false
        return false;
    }

    /**
     * Sets day time
     */
    public void setDayTime() {
        System.out.println("Time set to day");
        Scanner input = new Scanner(System.in);
        char choice;

        // Ask user whether to turn off all lights
        System.out.print("Do you want to turn off all lights in the"
                + " house (Y for yes, anything else for no)? ");
        choice = input.next().charAt(0);
        choice = Character.toUpperCase(choice);
        if (choice == 'Y') {
            // turn off all lights
            ArrayList<Device> devices;
            for (Room room : rooms) {
                devices = room.getDevicesList();
                for (Device device : devices) {
                    if (device instanceof Light) {
                        device.turnOff();
                    }
                }
            }
            System.out.println("All lights turned off");
        }

        // Turn on devices waiting for day time if there is enough power
        for (Device device : waitingListDay) {
            if (device.getMaxPowerConsumption() + getCurrentConsumption()
                    < maxAllowedPower) {
                // There is enough power, turn on device
                device.turnOn();
            } else {
                //There is not enough power, move device to waitingListPower
                waitingListPower.add(device);
            }
        }
        // Remove all devices from waitingListDay
        waitingListDay.clear();
        day = true;
    }

    /**
     * Sets night time
     */
    public void setNightTime() {
        Scanner input = new Scanner(System.in);
        int choice;
        System.out.println("Time set to night");
        ArrayList<Device> devices;
        // check for running noisy devices and ask user what to do
        for (Room room : rooms) {
            devices = room.getDevicesList();
            for (Device device : devices) {
                if (device instanceof Appliance) {
                    if (((Appliance) device).isNoisy() && device.getStatus()
                            == Device.ON) {
                        // ask user if it should be turned off
                        do {
                            System.out.println("The following device: "
                                    + device + " is noisy.\nDo you want to:"
                                    + "\n1. turn it off,\n2. put it"
                                    + " in standby,\n3. keep it on?");
                            choice = input.nextInt();
                        } while (choice < 1 && choice > 3);

                        switch (choice) {
                            case 1:
                                System.out.println("Turning off device");
                                device.turnOff();
                                break;
                            case 2:
                                System.out.println("Putting device on "
                                        + "standby");
                                device.setStatus(Device.STANDBY);
                                waitingListDay.add(device);
                                break;
                            default:
                                System.out.println("Keeping device on");
                                break;
                        }
                    }
                }
            }
        }
        day = false;
    }

    /**
     * Turns on the given device in the given room. Returns true if successful,
     * false otherwise
     */
    public boolean turnOnDevice(Device d, Room r) {
        for (Room room : rooms) {
            if (room.equals(r)) {
                // Found the room, turn on the device
                return room.turnOnDevice(d);
            }
        }
        return false;
    }

    /**
     * Turns on the given device in the room with the given room code. Returns
     * true if successful, false otherwise
     */
    public boolean turnOnDevice(Device d, String roomCode) {
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                // Found the room, turn on the device
                return room.turnOnDevice(d);
            }
        }
        return false;
    }

    /**
     * Turns Off the given device in the given room. Returns true if successful,
     * false otherwise
     */
    public boolean turnOffDevice(Device d, Room r) {
        for (Room room : rooms) {
            if (room.equals(r)) {
                // Found the room, turn on the device
                if (room.turnOffDevice(d)) {
                    for (Device device : waitingListPower) {
                        if (getCurrentConsumption()
                                + device.getMaxPowerConsumption()
                                < maxAllowedPower) {
                            device.turnOn();
                            waitingListPower.remove(device);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Turns Off the given device in the room with the given room code. Returns
     * true if successful, false otherwise
     */
    public boolean turnOffDevice(Device d, String roomCode) {
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                // Found the room, turn off the device
                if (room.turnOffDevice(d)) {
                    for (Device device : waitingListPower) {
                        if (getCurrentConsumption()
                                + device.getMaxPowerConsumption()
                                < maxAllowedPower) {
                            device.turnOn();
                            waitingListPower.remove(device);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Turns off all devices in the given room
     */
    public boolean shutDownOneRoom(Room r) {
        for (Room room : rooms) {
            if (room.equals(r)) {
                // Found room, turn off all devices
                room.turnOffAllDevices();
                return true;
            }
        }
        return false;
    }

    /**
     * Turns off all devices in the room with the given room code
     */
    public boolean shutDownOneRoom(String roomCode) {
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                // Found room, turn off all devices
                room.turnOffAllDevices();
                return true;
            }
        }
        return false;
    }

    /**
     * Turns off all devices in all rooms
     */
    public void shutDownAllDevices() {
        for (Room room : rooms) {
            room.turnOffAllDevices();
        }
    }

    /**
     * Searches for the room corresponding to the given room code. Returns the
     * room if it is found, null otherwise.
     */
    public Room searchRoomByCode(String roomCode) {
        for (Room room : rooms) {
            if (room.getCode().equals(roomCode)) {
                return room;
            }
        }
        return null;
    }

    /**
     * Searches for device corresponding to given id in all rooms. Returns the
     * device if found, null otherwise.
     */
    public Device searchDeviceById(int deviceId) {
        for (Room room : rooms) {
            Device d = room.searchDeviceById(deviceId);
            if (d != null) {
                return d;
            }
        }
        return null;
    }

    /**
     * Returns the power currently consumed by all devices in the system
     */
    public double getCurrentConsumption() {
        double consumption = 0;
        for (Room room : rooms) {
            consumption += room.getCurrentConsumption();
        }
        return consumption;
    }

    /**
     * Displays detailed information about the system
     */
    public void displayInfo() {
        System.out.println("Detailed information of the management system:"
                + "\nMax allowed power: " + maxAllowedPower
                + " watts.\nTime of day: " + ((day ? "day" : "night"))
                + ".\nRooms in the system: " + rooms.size()
                + "\nDetails of each room:");
        for (Room room : rooms) {
            System.out.println(room.toString());
        }
    }

    /**
     * Display the main menu of the system where the user can: enter admin mode,
     * enter user mode or exit.
     */
    public void displayMainMenu() {
        System.out.print("\nMAIN MENU:\nTo enter admin mode, press 1\n"
                + "To enter user mode, press 2"
                + "\nTo exit the system, press 3\nYour choice: ");
    }

    /**
     * Main method of ManagementSystem that the user interacts with
     */
    public void run() {
        Scanner input = new Scanner(System.in);
        int choice;
        String chosenPassword;
        boolean correctPassword;

        do { // main loop
            displayMainMenu(); // display main menu
            choice = input.nextInt(); // Get choice for mode
            input.nextLine(); // Empty buffer in case future input has spaces
            correctPassword = false; // true if user enters correct password

            switch (choice) {
                case 1: // admin mode
                    System.out.print("Enter the admin password to enter admin"
                            + " mode, or enter '?'"
                            + " to go back to the main menu: ");
                    // keep checking until password or "?" is entered
                    while (true) {
                        chosenPassword = input.nextLine(); // get password
                        if (chosenPassword.equals(adminPassword)) {
                            // correct password has been entered
                            correctPassword = true;
                            break;
                        }
                        if (chosenPassword.equals("?")) {
                            // user wants to go back to main menu
                            break;
                        }
                        // password is incorrect and is not  ?
                        System.out.print("Incorrect admin password. "
                                + "Try again or enter '?'"
                                + " to go back to the main menu: ");
                    }
                    if (correctPassword) {
                        // Correct password has been entered, enter admin mode
                        adminOperations();
                    }
                    break;

                case 2: // user mode
                    System.out.print("Enter the user password to enter user"
                            + " mode, or enter '?'"
                            + " to go back to the main menu: ");
                    // keep checking until password or "?" is entered
                    while (true) {
                        chosenPassword = input.nextLine(); // get password
                        if (chosenPassword.equals(userPassword)) {
                            // correct password has been entered
                            correctPassword = true;
                            break;
                        }
                        if (chosenPassword.equals("?")) {
                            // user wants to go back to main menu
                            break;
                        }
                        // password is incorrect and is not  ?
                        System.out.print("Incorrect user password. "
                                + "Try again or enter '?'"
                                + " to go back to the main menu: ");
                    }
                    if (correctPassword) {
                        // Correct password has been entered, enter admin mode
                        userOperations();
                    }

                    break;
                case 3: // exit the system
                    System.out.println("Exiting the system.");
                    break;
                default:
                    System.out.println("ERROR. ENTER 1, 2 OR 3.");
            }
        } while (choice != 3);
    }

    /**
     * Displays the menu for admins
     */
    public void displayAdminMenu() {
        System.out.print("\nADMIN MENU:\n"
                + "Press the number next to each operation to do it:\n"
                + "1. Change admin / user passwords\n"
                + "2. Change power mode to LOW, MEDIUM or HIGH\n"
                + "3. Set day/time mode\n4. Add/Delete/Search a room\n"
                + "5. Add/Delete/Search a Device\n6. Exit admin mode\n"
                + "Your choice: ");
    }

    /**
     * Displays the menu for users
     */
    public void displayUserMenu() {
        System.out.print("\nUSER MENU:\n"
                + "Press the number next to each operation to do it:\n"
                + "1.  Check all rooms info\n2.  Check all devices info\n"
                + "3.  Check all running devices\n"
                + "4.  Check all standby devices in the day waiting list\n"
                + "5.  Check all standby devices in the power waiting list\n"
                + "6.  Search for a room\n7.  Search for a device\n"
                + "8.  Turn on/ Turn off a device\n"
                + "9.  Turn off all devices from one specific room\n"
                + "10. Turn off all devices in the house\n"
                + "11. Check current power consumption\n"
                + "12. Set day/night mode\n"
                + "13. Exit control mode\n"
                + "Your choice: ");
    }

    /**
     * Performs admin operations
     */
    public void adminOperations() {
        Scanner input = new Scanner(System.in);
        int choice;
        //loop to keep on repeating the adminOperations until the user exits
        do {
            //loop that keeps on repeating if the choice is invalid
            do {
                displayAdminMenu();
                choice = input.nextInt();
                if (choice < 1 || choice > 7) {
                    //choice is invalid
                    System.out.println("Enter the number of a valid operation");
                }
            } while (choice < 1 || choice > 7);

            switch (choice) {
                case 1:
                    changeAdminAndUserPasswords();
                    break;
                case 2:
                    changePowerModes();
                    break;
                case 3:
                    changeTime();
                    break;
                case 4:
                    roomOperations();
                    break;
                case 5:
                    deviceOperations();
                    break;
                case 6:
                    System.out.println("Exiting admin mode");
                    break;
                //No default case, the choice is tested before the swtich
            }
        } while (choice != 6);
    }

    /**
     * Changes admin
     */
    public void changeAdminAndUserPasswords() {

        Scanner input = new Scanner(System.in);
        int changing_choice;
        //loop that keeps on repeating if the choice is invalid
        do {
            System.out.println("To change admin password press 1\n"
                    + "To change user password press 2");
            changing_choice = input.nextInt();
            if (changing_choice != 1 && changing_choice != 2) {
                System.out.println("Invalid input. Try again");
            }

        } while (changing_choice != 1 && changing_choice != 2);
        input.nextLine();//Flushing

        switch (changing_choice) {
            case 1:
                System.out.println("Enter the new admin password: ");
                String adminPassword = input.nextLine();
                if (!changeAdminPassword(adminPassword)) {
                    //Invalid password, operation could not be done.
                    System.out.println("Invalid password.Chack the constrains");
                } else {
                    //valid password has been set
                    System.out.println("Your password has changed!");
                }
                break;

            case 2:
                System.out.println("Enter the new user password");
                String userPassword = input.nextLine();
                if (!changeUserPassword(userPassword)) {
                    //Invalid password, operation could not be done.
                    System.out.println("Invalid password.Chack the constrains");
                } else {
                    //valid password has been set
                    System.out.println("Your password has changed!");
                }
                break;
            //No default case, the choice is tested before the switch
        }
    }

    public void changePowerModes() {
        Scanner input = new Scanner(System.in);
        int mode_choice;
        //loop that repeats if the mode choice is invalid
        do {
            System.out.println("Select one of the following power modes:\n"
                    + "Enter 1 for Low\n"
                    + "Enter 2 for Normal\n"
                    + "Enter 3 for High");
            mode_choice = input.nextInt();
        } while (mode_choice != 1 && mode_choice != 2 && mode_choice != 3);
        switch (mode_choice) {
            case 1:
                //setting the power to low
                maxAllowedPower = LOW;
                break;
            case 2:
                //setting the powe to normal 
                maxAllowedPower = NORMAL;
                break;
            case 3:
                //setting the power to high
                maxAllowedPower = HIGH;
                break;
            //No default case, the choice is tested before the swtich//
            }

        if (mode_choice == 1 || mode_choice == 2 || mode_choice == 3) {
            System.out.println("Your power mode has been successfully "
                    + "changed.");
        }

    }

    public void roomOperations() {
        Scanner input = new Scanner(System.in);
        int room_operation_choice;
        //loop that repeats if the choice is invalid//
        do {
            System.out.println("Choose the room operation you want "
                    + "to perform:\n"
                    + "- Enter 1 to add a room\n"
                    + "- Enter 2 to delete a room\n"
                    + "- Enter 3 to search for a room by code");
            room_operation_choice = input.nextInt();
            if (room_operation_choice != 1 && room_operation_choice != 2
                    && room_operation_choice != 3) {
                System.out.print("Enter a valid number: ");
            }
        } while (room_operation_choice != 1 && room_operation_choice != 2
                && room_operation_choice != 3);
        String code;
        String description;
        Room room;
        input.nextLine();//Flushing//
        switch (room_operation_choice) {
            case 1:
                System.out.println("Enter the room code:");
                code = input.nextLine();

                System.out.println("Enter the room description: ");
                description = input.nextLine();
                //Creating a room object  
                room = new Room(code, description);

                if (addRoom(room)) {
                    System.out.println("The room has been added successfully");
                } else {
                    System.out.println("The room already exists!");
                }
                break;
            case 2:
                System.out.println("Enter the room code: ");
                code = input.nextLine();

                if (removeRoom(code)) {
                    System.out.println("The room has been removed successfully");
                } else {
                    System.out.println("The room does not exist in the system!");
                }

                break;
            case 3:
                System.out.println("Enter the room code: ");
                code = input.nextLine();
                if (searchRoomByCode(code) == null) {
                    System.out.println("The room is not found");
                } else {
                    System.out.println("The room exists.");
                }
                break;
        }
    }

    public void deviceOperations() {
        Scanner input = new Scanner(System.in);
        int device_operations_choice;
        //loop that keeps on repeating if the choice is invalid
        do {
            System.out.println("Choose the device operation you want to perform:\n"
                    + "- Enter 1 to add a device\n"
                    + "- Enter 2 to delete a device\n"
                    + "- Enter 3 to search for a device by ID");
            device_operations_choice = input.nextInt();
        } while (device_operations_choice != 1 && device_operations_choice != 2
                && device_operations_choice != 3);

        int id;
        double maxPowerConsumption;
        String name, code;
        Device d;
        input.nextLine();

        switch (device_operations_choice) {
            case 1:
                //Invoking the method to create a Device object from the user 
                d = createDevice();
                System.out.println("Enter the room code you want to add the "
                        + "device to: ");

                code = input.nextLine();
                if (addDevice(d, code)) {
                    System.out.println("The device has been added to the "
                            + "room successfully");
                } else {
                    System.out.println("The device is not added!"
                            + "The room is not in the system!");
                }
                break;

            case 2:
                System.out.println("Enter the device Id: ");
                id = input.nextInt();

                System.out.println("Enter the room code u want to remove the "
                        + "device from: ");
                input.nextLine();
                code = input.nextLine();
                if (removeDevice(id, code)) {
                    System.out.println("The device was removed successfully");
                } else {
                    System.out.println("The device does not exist!!!");
                }
                break;
            case 3:
                System.out.println("Enter the device ID: ");
                id = input.nextInt();
                if (searchDeviceById(id) == null) {
                    System.out.println("The device is not found.");
                } else {
                    System.out.println("The device exists.");
                }
                break;
        }
    }

    /**
     * Creates a device
     */
    public Device createDevice() {
        Scanner input = new Scanner(System.in);
        int choice;
        boolean critical = false;

        System.out.print("Enter the device Id: ");
        int id = input.nextInt();

        System.out.print("Enter the device's name: ");
        input.nextLine();
        String name = input.nextLine();

        System.out.println("Enter the maximum power consumption: ");
        double maxPowerConsumption = input.nextDouble();

        System.out.print("Is the device critical? (Y for yes, anything"
                + " else for no) ");
        choice = input.next().charAt(0);
        if (Character.toUpperCase(choice) == 'Y') {
            critical = true;
        }
        do {
            System.out.print("What type of device do you want to create?\n"
                    + "1. A normal device\n"
                    + "2. A light\n"
                    + "3. An appliance"
                    + "\nYour answer: ");
            choice = input.nextInt();
        } while (choice < 1 || choice > 3);

        switch (choice) {
            case 1:
                // normal device
                System.out.println("Created normal device.");
                //Creates a Device object from the user input
                return new Device(id, name, maxPowerConsumption, critical);
            case 2:
                // light
                boolean adjustable = false;
                System.out.print("Is the light adjustable? (Y for yes, anything"
                        + " else for no) ");
                choice = input.next().charAt(0);
                if (Character.toUpperCase(choice) == 'Y') {
                    adjustable = true;
                }
                System.out.println("Created light.");
                //Creates a Light object from the user input
                return new Light(id, name, maxPowerConsumption, critical,
                        adjustable);

            default:
                // Appliance
                boolean noisy = false;
                int numLevels;
                System.out.print("Is the appliance noisy? (Y for yes, anything"
                        + " else for no) ");
                choice = input.next().charAt(0);
                //Checking if the device is noisy
                if (Character.toUpperCase(choice) == 'Y') {
                    noisy = true;
                }
                //loop that repeats when the numLevels are invalid
                do {
                    System.out.print("How many powerLevels does your appliance "
                            + "have? ");
                    numLevels = input.nextInt();
                    if (numLevels <= 0) {
                        System.out.println("Enter a positive number.");
                    }
                } while (numLevels <= 0);
                //Creating an array for the power levels
                int[] powerLevels = new int[numLevels];
                System.out.println("Enter the levels of the appliance"
                        + " (invalid values will be discarded)");
                for (int i = 0; i < numLevels; i++) {
                    System.out.print("Level " + (i + 1) + ": ");
                    powerLevels[i] = input.nextInt();
                }
                System.out.println("Created appliance.");
                //Creates an Appliance object from the user input
                return new Appliance(id, name, maxPowerConsumption, critical,
                        powerLevels, noisy);

        }

    }

    /**
     * Performs user operations until user quits user mode
     */
    public void userOperations() {
        Scanner input = new Scanner(System.in);
        int choice;
        //loop that keeps on repeating user operations until the user exits
        do {
            //loop that repeats when the choice is invalid
            do {
                displayUserMenu();
                choice = input.nextInt();
                if (choice < 1 || choice > 13) {
                    System.out.println("Enter the number of a valid operation");
                }
            } while (choice < 1 || choice > 13);

            switch (choice) {
                case 1:
                    displaySummaryAllRooms();
                    break;
                case 2:
                    checkAllDevicesInfo();
                    break;
                case 3:
                    checkAllRunningDevices();
                    break;
                case 4:
                    checkDayWaitingDevices();
                    break;
                case 5:
                    checkPowerWaitingDevices();
                    break;
                case 6:
                    searchForRoom();
                    break;
                case 7:
                    searchForDevice();
                    break;
                case 8:
                    changeDeviceStatus();
                    break;
                case 9:
                    turnOffOneRoom();
                    break;
                case 10:
                    shutDownAllDevices();
                    System.out.println("All devices have been turned off.");
                    break;
                case 11:
                    System.out.println("Current power consumption: "
                            + getCurrentConsumption() + " Watts.");
                    break;
                case 12:
                    changeTime();
                    break;
                case 13:
                    System.out.println("Exiting control mode");
                    break;
            }
        } while (choice != 13);
    }

    /**
     * Displays all information about every device in the system
     */
    public void checkAllDevicesInfo() {
        ArrayList<Device> devices;
        System.out.println("Information about every device in the system:");
        for (Room room : rooms) {
            devices = room.getDevicesList();
            for (Device device : devices) {
                System.out.println(device);
            }
        }
    }

    /**
     * Displays all information about every running device in the system
     */
    public void checkAllRunningDevices() {
        ArrayList<Device> devices;
        System.out.println("Information about every running device in the"
                + " system:");
        for (Room room : rooms) {
            devices = room.getDevicesList();
            for (Device device : devices) {
                if (device.getStatus() == Device.ON) {
                    System.out.println(device);
                }
            }
        }
    }

    /**
     * Displays information about all devices on standby waiting for daytime
     */
    public void checkDayWaitingDevices() {
        System.out.println("All devices waiting for daytime:");
        for (Device device : waitingListDay) {
            System.out.println(device.toString());
        }
    }

    /**
     * Displays information about all devices on standby waiting for enough
     * power to operate
     */
    public void checkPowerWaitingDevices() {
        System.out.println("All devices waiting for enough power to operate:");
        for (Device device : waitingListPower) {
            System.out.println(device.toString());
        }
    }

    /**
     * Searches for a room using the room code and displays its detailed
     * information
     */
    public void searchForRoom() {
        Scanner input = new Scanner(System.in);
        String code;

        System.out.print("Enter the code of the room you are searching for: ");
        code = input.next();
        displayDetailsOneRoom(code);

    }

    /**
     * Searches for a device using the device id and displays its detailed
     * information
     */
    public void searchForDevice() {
        Scanner input = new Scanner(System.in);
        int id;
        System.out.print("Enter the id of the device you are searching for: ");
        id = input.nextInt();

        Device device = searchDeviceById(id);
        //Checking if the device is found or not
        if (device != null) {
            //The device is found
            System.out.println("Found a device with this id:\n" + device);
        } else {
            //The device is not found
            System.out.println("Could not find a device with this id.");
        }
    }

    /**
     * Turns off the room the user wants to turn off
     */
    public void turnOffOneRoom() {
        Scanner input = new Scanner(System.in);
        String code;

        System.out.print("Enter the code of the room you want to turn off: ");
        code = input.next();

        if (shutDownOneRoom(code)) {
            System.out.println("The room was successfuly shut down.");
        } else {
            System.out.println("The room does not exist.");
        }
    }

    /**
     * Switch time to day or night
     */
    public void changeTime() {
        Scanner input = new Scanner(System.in);
        int choice;
        //loop that repeats when the choice is invalid
        do {
            System.out.print("Enter 1 for day time, 2 for night time: ");
            choice = input.nextInt();
            if (choice != 1 && choice != 2) {
                System.out.println("Enter a valid number.");
            }
        } while (choice != 1 && choice != 2);

        if (choice == 1) {
            setDayTime();
            //the choice is tested above therefore no need to check again
        } else {
            setNightTime();
        }
    }

    /**
     * Change device status to on, off, or standby
     */
    public void changeDeviceStatus() {
        Scanner input = new Scanner(System.in);
        String roomCode;
        int deviceId;
        int choice;

        System.out.print("Enter the code of the room you are searching for: ");
        roomCode = input.next();

        Room room = searchRoomByCode(roomCode);
        if (room != null) {
            // Found room, ask for device
            System.out.print("Enter the id of the device you are searching"
                    + " for: ");
            deviceId = input.nextInt();
            Device d = searchDeviceById(deviceId); // device found
            if (room.searchDeviceById(deviceId) != null) {
                // Found the device in the room, ask user what to do with it
                do {
                    System.out.print("Enter 1 to turn on the"
                            + " device, and 2 to turn it off: ");
                    choice = input.nextInt();
                } while (choice != 1 && choice != 2);

                switch (choice) {
                    case 1:
                        // Turn on the device
                        if (d.getMaxPowerConsumption() + getCurrentConsumption()
                                < maxAllowedPower) {
                            if (day) {
                                turnOnDevice(d, roomCode);
                            } else if (d instanceof Appliance) {
                                if (!((Appliance) d).isNoisy()) {
                                    turnOnDevice(d, roomCode);
                                } else {
                                    int c;
                                    do {
                                        System.out.println("This device is "
                                                + "noisy. Do you want to:\n"
                                                + "1. to turn it on\n"
                                                + "2. put it in standby\n"
                                                + "3. cancel");
                                        c = input.nextInt();
                                    } while (c < 1 || c > 3);
                                    if (c == 1) {
                                        turnOnDevice(d, roomCode);
                                    } else if (c == 2) {
                                        d.setStatus(Device.STANDBY);
                                        waitingListDay.add(d);
                                    }
                                }
                            } else {
                                turnOnDevice(d, roomCode);
                            }
                        } else {
                            // Add device to power waiting list.
                            waitingListPower.add(d);
                        }
                        break;
                    case 2:
                        // Turn off
                        String password;
                        if (d.isCritical()) {
                            System.out.println("You are about to turn off a "
                                    + "critical device. Please enter the"
                                    + " admin password to confirm,"
                                    + " or '?' to cancel the operation: ");
                            while (true) {
                                password = input.next();
                                if (password.equals(adminPassword)) {
                                    System.out.println("Critical device"
                                            + " turned off");
                                    turnOffDevice(d, roomCode);
                                    break;
                                } else if (password.equals("?")) {
                                    System.out.println("Operation cancelled");
                                    break;
                                } else {
                                    System.out.print("Incorrect admin password."
                                            + " Try again or enter '?'"
                                            + " to go back to the main menu: ");
                                }
                            }
                        } else {
                            turnOffDevice(d, roomCode);
                        }
                        // Turn on devices in waiting list power.
                        break;
                }
            } else {
                System.out.println("Could not find a device "
                        + "with this id in this room.");
            }
        } else {
            System.out.println("Could not find a room with this code.");
        }
    }
}
