/*
 * Represents an electrical device.
 */
package oopproject;

public class Device {

    private int id; // unique id of each device
    private String name; // device name
    private int status; // status of the device (OFF, ON or STANDBY)
    private double maxPowerConsumption; // max power consumed by device when ON
    private boolean critical; // true if this is a critical device

    public static final int OFF = 0; // integer value for OFF status
    public static final int ON = -1; // integer value for ON status
    public static final int STANDBY = 2; // integer value for STANDBY status

    /**
     * Creates a device with the given id, name, maxPowerConsumption with
     * default status(non-critical)
     */
    public Device(int id, String name, double maxPowerConsumption) {
        this(id, name, maxPowerConsumption, false);
    }

    /**
     * Creates a device with the given id, name, maxPowerConsumption and
     * critical status
     */
    public Device(int id, String name, double maxPowerConsumption,
            boolean critical) {
        setId(id);
        setName(name);
        setMaxPowerConsumption(maxPowerConsumption);
        setCritical(critical);
    }

    /**
     * Sets id to given value if it is between 100 and 999, 0 otherwise
     */
    public void setId(int id) {
        //Checking if the given id is between 100 and 999
        if (id >= 100 && id <= 999) {
            //condition is met, setting the given value to id
            this.id = id;
        } else {
            //setting the id to 0 otherwise
            this.id = 0;
        }
    }

    /**
     * Sets name to given value
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets status to given value if it corresponds to one of the 3 states. Do
     * nothing if the given value is invalid.
     */
    public void setStatus(int status) {
        if (status == ON || status == OFF || status == STANDBY) {
            this.status = status;
        }
    }

    /**
     * Sets max power consumption to given value if positive, 50 otherwise
     */
    public void setMaxPowerConsumption(double maxPowerConsumption) {
        if (maxPowerConsumption > 0) {
            this.maxPowerConsumption = maxPowerConsumption;
        } else {
            this.maxPowerConsumption = 50;
        }
    }

    /**
     * Sets whether the device is critical(true) or non-critical (false)
     */
    public void setCritical(boolean critical) {
        this.critical = critical;
    }

    /**
     * Returns id
     */
    public int getId() {
        return id;
    }

    /**
     * Returns name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns status
     */
    public int getStatus() {
        return status;
    }

    /**
     * Returns max power consumption
     */
    public double getMaxPowerConsumption() {
        return maxPowerConsumption;
    }

    /**
     * Returns critical status
     */
    public boolean isCritical() {
        return critical;
    }

    /**
     * Turn on the device
     */
    public void turnOn() {
        status = ON;
    }

    /**
     * Turn off the device
     */
    public void turnOff() {
        status = OFF;
    }

    /**
     * Returns max power consumption if the device is on, 0 otherwise
     */
    public double getCurrentConsumption() {
        if (status == ON) {
            return maxPowerConsumption;
        }
        return 0;
    }

    /**
     * Returns a String representation of the device
     */
    public String toString() {
        return "id=" + id + " , name=" + name + ", " + ((status == ON) ? "ON"
                : (status == OFF) ? "OFF" : "STAND BY")
                + ", maximum power consumption = " + maxPowerConsumption + ", "
                + ((isCritical()) ? "" : "not ") + "critical";
    }

    /**
     * Returns true if given object is equal to this device, false otherwise
     */
    public boolean equals(Object o) {
        // Checking if the object is a Device//
        if (o instanceof Device) {
            /*
            Checking if the ids are equal
            of they are returns true if they are not false
             */
            return id == ((Device) o).id;
        }
        //The object is not an instance of device therefore false//
        return false;
    }
}
