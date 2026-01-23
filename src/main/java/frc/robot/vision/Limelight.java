package frc.robot.vision;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;

/*
 * This class is used to communicate with the limelight camera.
 * It will retrieve target offsets and visibility data.
 */

public class Limelight {
    // Defining the Limelight Network so we can get data off of it
    private static final NetworkTable table = NetworkTableInstance.getDefault().getTable("limelight");

    // Finding tx = how many degrees left or right the target is from center
    public static double getTx() {
        return table.getEntry("tx").getDouble(0.0); // Defaults to 0.0 if nothing returned
    }

    // Finding out if there is a valid target with the right ID
    public static boolean hasTarget() {
        double id = 1; // The id we are trying to find

        double tv = table.getEntry("tv").getDouble(0); // If there are any valid targets
        double tid = table.getEntry("tid").getDouble(-1); // The id found

        boolean isTarget = tv >= 1; // one or more targets = true
        boolean isID = tid == id; // is it the correct id?

        // Testing line.
        System.out.println("tv: " + tv + ", tid: " + tid + ", isTarget: " + isTarget + ", isID: " + isID);

        return isTarget && isID; // Checking for both isTarget and isID otherwise false.
    }
}
