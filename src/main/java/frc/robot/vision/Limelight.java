package frc.robot.vision;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;

/*
 * This class is used to communicate with the limelight camera.
 * It will retrieve target offsets and visibility data.
 */

public class Limelight {
    /* 
     * First we have to get the network the limelight uses
     * Limelights publish their data under the name "limelight" which is why you see it as the key here.
     * 
     * For Newbies:
     * private: makes it so only this class can see the variable
     * static: makes it so that this variable is shared among different objects created under this class
     * final: makes this value unchangable unless it changes itself.
     * boolean: true or false
     * 
     * Some Terms to Know Before Moving Forward:
     * Class: A type of something (Ex: Dog)
     * Object: Instances of a class (Ex: John's Dog)
     * Method: defined robot code which runs when called upon
     * 
     * Advanced:
     * NetworkTable: A class which can read and write data from the limelight to the 
     *               robot in the form of a table of tx (Horizontal Angle), tv (Boolean: Valid Target), 
     *               and ty (Vertical Angle).
     * NetworkTableInstance: A class that manages all networktables.
     * NetworkTablesInsatnce.getDefault(): A method 
     */
    private static final NetworkTable table = NetworkTableInstance.getDefault().getTable("limelight");

    public Limelight() {
    }
    /*
     * Now we have to find the tx of the limelight.
     * tx = how many degrees left or right the target is from center
     * 
     * For Newbies:
     * public: Makes this method available to see in other classes.
     * double: A type of variable; Can hold decimal values up to the 15-17 significant figures.
     * return: when the method is called, we get this in return after it has run
     * 
     * Advanced:
     * table.getEntry: This gets the entry chosen (key) from the table
     * .getDouble: This returns the value as a double, defaulting to 0.0 if nothing is retrieved.
     */
    public static double getTx() {
        return table.getEntry("tx").getDouble(0.0);
    }

    /*
     * Now we need to find the tv of the limelight.
     * tv = whether or not there is a valid target in the camera area
     * 
     * We use concepts we have already learned here except "... == 1"
     * "... == 1" basically checks if the recieved value from table.getEntry(blah blah blah)
     * is 1 or not. Then it will return a true or false value based on that assesment.
     */
    public static boolean hasTarget() {
        double id = 1;

        double tv = table.getEntry("tv").getDouble(0);
        double tid = table.getEntry("tid").getDouble(-1);

        boolean isTarget = tv >= 1;
        boolean isID = tid == id;

        System.out.println("tv: " + tv + ", tid: " + tid + ", isTarget: " + isTarget + ", isID: " + isID);

        return isTarget && isID;
    }
}
