/*
 * A room object represents one room in the house.
 * A list of devices is associated to each room.
 */
package oopproject;

import java.util.ArrayList;

public class Room {

    // Attributes
    private String code; // unique room code
    private String description; // room description
    private ArrayList<Device> devicesList; // all devices in the room

    // Constructor
    /**
     * Creates a room with the given code and description
     */
    public Room(String code, String description) {
        //Invoking the setRoom method
        setRoom(code, description);
        //Room object and arrayList are created
    }

    // Setters
    /**
     * Set room code and description
     */
    private void setRoom(String code, String description) {
        //Calling the code setter
        setCode(code);
        //Calling the description setter
        setDescription(description);
        //Creating an ArrayList of Devices
        devicesList = new ArrayList<Device>();
    }

    /**
     * Sets room code
     */
    private void setCode(String code) {
        this.code = code;
    }

    /**
     * Sets room description
     */
    private void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets devices in the room
     */
    public void setDevicesList(ArrayList<Device> devicesList) {
        this.devicesList = devicesList;
    }

    // Getters
    /**
     * Returns room code
     */
    public String getCode() {
        return code;
    }

    /**
     * Returns room description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns devices in the room
     */
    public ArrayList<Device> getDevicesList() {
        return devicesList;
    }

    // Other methods
    /**
     * Returns number of lights in the room
     */
    public int getNbLights() {
        int count = 0;
        for (int i = 0; i < devicesList.size(); i++) {
            if (devicesList.get(i) instanceof Light) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns number of appliances in the room
     */
    public int getNbAppliances() {
        int count = 0;//Counter of appliances//
        //Loop that goes from element 0 till the last filled index//
        for (int i = 0; i < devicesList.size(); i++) {
            //Checking if the device is an appliance//
            if (devicesList.get(i) instanceof Appliance) {
                //the device is an appliance//
                count++;//Incrementing the appliacnce counter//
            }
            //If the device is not an appliance no action is made//
        }
        //Returning the number of appliances//
        return count;
    }

    /**
     * Returns the power currently consumed by all devices in the room
     */
    public double getCurrentConsumption() {
        double consumption = 0;
        //Loop that goes from element 0 till the last filled index//
        for (int i = 0; i < devicesList.size(); i++) {
            //taking each device and calling the getCurrentConsumption method//
            //And adding it to consumption//
            consumption += devicesList.get(i).getCurrentConsumption();
        }
        //Returning the Room's Current Consumption//
        return consumption;
    }

    /**
     * Adds new device to the list of devices if not already available. Returns
     * true if adding was successful, false if the device was already in the
     * list of devices
     */
    public boolean addDevice(Device d) {
        //Loop that goes from element 0 till the last filled index//
        for (int i = 0; i < devicesList.size(); i++) {
            //Checking if the device already exists in the list//
            if (devicesList.get(i).getId() == d.getId()) {
                // Device is already in the list, return false
                return false;
            }
        }
        // Device is not in the list, add it and return true
        devicesList.add(d);
        return true;
    }

    /**
     * Removes the device from the list of devices. Returns true if removal is
     * successful, false otherwise (if device was not found)
     */
    public boolean removeDevice(Device d) {
        //Loop that goes from element 0 till the last filled index//
        for (int i = 0; i < devicesList.size(); i++) {
            //Checking if the device exists//
            if (devicesList.get(i).getId() == d.getId()) {
                // Device is in the list, remove it and return true
                devicesList.remove(i);
                return true;
            }
        }
        // Device is not in the list, return false
        return false;
    }

    /**
     * Returns the device with the specified id if it exists in the list.
     * Returns null otherwise
     */
    public Device searchDeviceById(int id) {
        //Loop that goes from element 0 till the last filled index//
        for (int i = 0; i < devicesList.size(); i++) {
            //Checking if the deviceID is equal to another Device's ID in the list//
            if (devicesList.get(i).getId() == id) {
                // Device is in the list
                return devicesList.get(i);
            }
        }
        // Device is not in the list
        return null;
    }

    /**
     * Returns a string representation of the room with all the details of all
     * devices
     */
    public String toString() {
        //A loop is used therefore we need to use StringBuilder//
        StringBuilder sb = new StringBuilder();
        sb.append("Room Code: " + code + "\nRoom Description: " + description
                + "\nDevices in the room:\n");
        for (int i = 0; i < devicesList.size(); i++) {
            sb.append(devicesList.get(i).toString() + "\n");
        }
        return sb.toString();
    }

    /**
     * returns a string representation of the room with only the total number of
     * devices and the number of lights and appliances in the room
     */
    public String toBriefString() {
        int numDevices = devicesList.size();
        return "Room Code: " + code + "\nRoom Description: " + description
                + "\nThis room contains " + (numDevices == 0
                        ? "no devices" : (numDevices == 1
                                ? ("one device, which is " + ((getNbLights()
                                == 1)
                                        ? "a light." : getNbAppliances() == 1
                                                ? "an appliance."
                                                : "a normal device."))
                                : numDevices + " devices"
                                + " in total, of which there are "
                                + getNbLights()
                                + " lights and " + getNbAppliances()
                                + " appliances."));
    }

    // ADDED METHODS
    /**
     * Turns on the given device in the room, and sets its level if it has one
     */
    public boolean turnOnDevice(Device d) {

        java.util.Scanner input = new java.util.Scanner(System.in);
        int level;

        // loop over every device
        for (Device device : devicesList) {
            if (device.equals(d)) {
                // found the device
                if (device instanceof Light) {
                    // device is a light
                    // get level from user
                    do {
                        System.out.print("Enter the light power level "
                                + "(between 0 and 100): ");
                        level = input.nextInt();
                        if (level < 0 || level > 100) {
                            System.out.println("Invalid level.");
                        }
                    } while (level < 0 || level > 100);

                    // turn on the light to the level the user chose
                    ((Light) device).turnOn(level);

                } else if (device instanceof Appliance) {
                    // device is an appliance
                    // get number of levels of the appliance
                    int levelNum = ((Appliance) device).getPowerLevels().length;

                    // get level from user
                    do {
                        System.out.print("Enter the appliance power level "
                                + "(between 0 and " + levelNum + ") : ");
                        level = input.nextInt();
                    } while (level < 0 || level > levelNum);

                    // turn on the appliance to the level the user chose
                    ((Appliance) device).turnOn(level);
                } else {
                    // device is a normal device
                    device.turnOn();
                }
                return true;
            }

        }
        //The device does not exist in the deviceList
        return false;
    }

    /**
     * Turns off the given device in the room
     */
    public boolean turnOffDevice(Device d) {
        //Loop that goes from element 0 till the last filled index
        for (Device device : devicesList) {
            //Checking if the device exists
            if (device.equals(d)) {
                //Device exits, turning it off
                device.turnOff();
                return true;
            }
            //The device does not exist
        }
        return false;
    }

    /**
     * Turns off all devices in the room
     */
    public void turnOffAllDevices() {
        //Loop that goes from element 0 till the last filled index//
        for (Device device : devicesList) {
            //Each device is getting turnOff one by one//
            device.turnOff();
        }
    }

    /**
     * Checks if this room is equal to the given room by comparing room codes
     */
    public boolean equals(Object o) {
        //Testing if the object is a room//
        if (o instanceof Room) {
            //Comparing the code of room and returns true if equal, false otherwise//
            return code.equals(((Room) o).code);
        }
        //The object is not a room//
        return false;
    }

    /**
     * Removes the device with the given id from the list of devices. Returns
     * true if removal is successful, false otherwise (if device was not found)
     */
    public boolean removeDevice(int deviceId) {
        //Loop that goes from element 0 till the last filled index//
        for (int i = 0; i < devicesList.size(); i++) {
            //Checking if the device is in the list//
            if (devicesList.get(i).getId() == deviceId) {
                // Device is in the list, remove it and return true
                devicesList.remove(i);
                return true;
            }
        }
        // Device is not in the list, return false
        return false;
    }

}
