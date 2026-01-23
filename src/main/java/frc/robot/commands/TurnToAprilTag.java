package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.RunCommand;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.vision.Limelight;

/*
 * this command rotates the robot towards the april tag using the limelight
 */
public class TurnToAprilTag {
    
    // Creates a RunCommand that rotates the robot to face the AprilTag when called
    public static RunCommand create(DriveSubsystem drive) {
        /*
        * PIDController is used for rotational alignment
        * P (Proportional): How aggressive to turn towards the robot
        * I (Integral): Helps offset error P cannot fix alone (slowly changes power)
        * D (Derivative): Decelerates near target to prevent overshoot
        */
        PIDController pid = new PIDController(0.025, 0.00, 0.00);
        
        // If robot withing +-0.1 degree -> you're good.
        pid.setTolerance(0.1);

        return new RunCommand(() -> {
            // Does the Limelight have a valid target in sight?
            if (!Limelight.hasTarget()) {
                // If not, don't move.
                drive.stop();
                return;
            }

            // Get horizontal error
            // - = target left; + = target right
            double error = Limelight.getTx();

            // Calcualte how much we need to turn
            double rotation = pid.calculate(error);

            // Prevents the robot from rotating insanely fast
            rotation = MathUtil.clamp(rotation, -0.9, 0.9);
            
            // Actually rotates the robot through the drivetrain
            System.out.println(rotation);
            drive.arcadeDrive(0, -rotation); // Needs to be negative for some reason to work...
        }, drive);
    }
}
