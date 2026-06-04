/*
 * Represents a heavy appliance.
 */
package oopproject;

import java.util.Arrays;

public class Appliance extends Device {

    private int[] powerLevels; // array of power consumption percentages
    private int currentLevel; // current mode (index in powerLevels[])
    boolean noisy; // whether the appliance is noisy or not

    /**
     * Creates an appliance with the given id, name, max power consumption,
     * power levels and boolean value for noisy
     */
    public Appliance(int id, String name, double maxPowerConsumption,
            int[] powerLevels, boolean noisy) {
        /*
        Calling the constructor with the most parameters and
        Setting critical to its default value which is false
         */
        this(id, name, maxPowerConsumption, false, powerLevels, noisy);
    }

    /**
     * Creates an appliance with the given id, name, max power consumption,
     * critical status, power levels and boolean value for noisy
     */
    public Appliance(int id, String name, double maxPowerConsumption,
            boolean critical, int[] powerLevels, boolean noisy) {
        //Invokes the constructor of the Device class
        super(id, name, maxPowerConsumption, critical);
        setPowerLevels(powerLevels);
        setNoisy(noisy);
    }

    /**
     * Sets power levels and sorts all levels in ascending order if all levels
     * are between 0 and 100. Invalid values will be discarded
     */
    public void setPowerLevels(int[] powerLevels) {
        int count = 0;//counter for invalid powerLevels
        //Counting the invalid powerLevel value inside the array
        for (int i = 0; i < powerLevels.length; i++) {
            //Checking if the value is invalid
            if (powerLevels[i] < 0 || powerLevels[i] > 100) {
                //Incrementing the count of invalid values
                count++;
            }
        }
        //Creating a temporary array the size of powerLevels that are valid
        int[] temp = new int[powerLevels.length - count];
        for (int i = 0, j = 0; i < powerLevels.length; i++) {
            //Checking the valid values
            if (powerLevels[i] >= 0 && powerLevels[i] <= 100) {
                //Filling the temporary array with the valid values
                temp[j] = powerLevels[i];
                //Incrementing j only when a value is added into temp
                j++;
            }
        }
        //Sorting the array
        Arrays.sort(temp);
        //Assigning the powerLevels to temp
        this.powerLevels = temp;
    }

    /**
     * Sets current level if given value is acceptable, does nothing otherwise
     */
    public void setCurrentLevel(int currentLevel) {
        if (currentLevel >= 0 && currentLevel < powerLevels.length) {
            this.currentLevel = currentLevel;
        }
    }

    /**
     * Sets whether the appliance is noisy (true) or not (false)
     */
    public void setNoisy(boolean noisy) {
        this.noisy = noisy;
    }

    /**
     * Returns the power levels
     */
    public int[] getPowerLevels() {
        return powerLevels;
    }

    /**
     * Returns the current level (NOT the consumption percentage)
     */
    public int getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Returns whether the appliance is noisy (true) or not (false)
     */
    public boolean isNoisy() {
        return noisy;
    }

    /**
     * Turns on the appliance on power level 0
     */
    public void turnOn() {
        //Invoking the turnOn from Device class
        super.turnOn();
        //Setting the currrent level to 0
        setCurrentLevel(0);
    }

    /**
     * Turns on the appliance on the given power level
     */
    public void turnOn(int level) {
        //Invoking the turnOn from Device class
        super.turnOn();
        //Setting the level to the given value
        setCurrentLevel(level);
    }

    /**
     * Returns the real power consumption of the appliance if it is on, zero
     * otherwise
     */
    public double getCurrentConsumption() {
        //Checking if the appliance is on
        if (getStatus() == ON) {
            //The appliance is on
            //Returns the currentConsumption
            return powerLevels[currentLevel] / 100.0 * getMaxPowerConsumption();
        }
        //The appliance is off therefore returns 0
        return 0;
    }

    /**
     * Returns a String representation of the light
     */
    public String toString() {
        //Using a loop therefore Stringbuilder needed
        StringBuilder sb = new StringBuilder();
        sb.append("Appliance{ " + super.toString() + ",power Levels = {");
        for (int i = 0; i < powerLevels.length - 1; i++) {
            sb.append(powerLevels[i] + ",");
        }
        sb.append(powerLevels[powerLevels.length - 1] + "} , level = "
                + currentLevel + ", " + ((noisy) ? "" : "not ") + "noisy }");
        return sb.toString();
    }
}
