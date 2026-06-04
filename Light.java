/*
 * Represents a lighting device.
 */
package oopproject;

public class Light extends Device {

    private boolean adjustable; // whether the light intensity can be adjusted
    private int level; // indicates the intensity level (percentage)

    /**
     * Creates a light with the given id, name and maxPowerConsumption with
     * non-critical status and non-adjustable intensity
     */
    public Light(int id, String name, double maxPowerConsumption) {
        this(id, name, maxPowerConsumption, false, false);
    }

    /**
     * Creates a light with the given id, name, maxPowerConsumption and boolean
     * value for adjustability, with non-critical behavior
     */
    public Light(int id, String name, double maxPowerConsumption,
            boolean adjustable) {
        this(id, name, maxPowerConsumption, false, adjustable);
    }

    /**
     * Creates a light with the given id, name, maxPowerConsumption critical
     * status and boolean value for adjustability
     */
    public Light(int id, String name, double maxPowerConsumption,
            boolean critical, boolean adjustable) {
        //invoking the constructor of the Device class
        super(id, name, maxPowerConsumption, critical);
        //Calling the setter and setting adjustable to the given value
        setAdjustable(adjustable);
        //calling the setter and setting level to its default value
        setLevel(100);
    }

    /**
     * Sets light to be adjustable (true) or non-adjustable (false) based on the
     * user's choice
     */
    public void setAdjustable(boolean adjustable) {
        this.adjustable = adjustable;
    }

    /**
     * Sets level of intensity to given level it is between 0 and 100 AND if the
     * light is adjustable The default level value is in the constructor
     */
    public void setLevel(int level) {
        if (level >= 0 && level <= 100 && adjustable) {
            this.level = level;
        }
    }

    /**
     * Returns adjustable attribute
     */
    public boolean isAdjustable() {
        return adjustable;
    }

    /**
     * Returns intensity level
     */
    public int getLevel() {
        return level;
    }

    /**
     * Turns on the light with maximum intensity level
     */
    public void turnOn() {
        //turns on the device
        super.turnOn();
        //Sets the level to its default value
        setLevel(100);
    }

    /**
     * Turns on the light with specified intensity level
     */
    public void turnOn(int level) {
        //turns on the device
        super.turnOn();
        //sets the given level if the conditions are met
        setLevel(level);
    }

    /**
     * Returns the real power consumption of the light if it is on, zero
     * otherwise
     */
    public double getCurrentConsumption() {
        if (getStatus() == ON) {
            //device is on therefore returns the current consumption
            return level / 100.0 * getMaxPowerConsumption();
        }
        //the device is off, returns 0
        return 0;
    }

    /**
     * Returns a String representation of the light
     */
    public String toString() {
        return "Light{ " + super.toString() + ", " + ((adjustable)
                ? "" : "not ") + "adjustable, level = " + level + "}";
    }
}
