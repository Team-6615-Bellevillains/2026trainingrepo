package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;

/*
 * Controls the robots drivetrain (left and right motors)
 * Every driving command will speak to this
 */
public class DriveSubsystem extends SubsystemBase {

    // Defining motors based on ID and motor type
    private final SparkMax leftMotor = new SparkMax(2, MotorType.kBrushed);
    private final SparkMax rightMotor = new SparkMax(1, MotorType.kBrushed);

    // Initializing the DriveSubystem class
    public DriveSubsystem() {

        /* INVERTING RIGHT MOTOR */
        SparkMaxConfig config = new SparkMaxConfig();
        config.inverted(true);  // makes the inverted configuration

        rightMotor.configure( // Configures the right motor
            config, // The configuration we want to apply
            ResetMode.kResetSafeParameters, // Puts safe parameters on the motor
            PersistMode.kPersistParameters // Safes to motor nonviolite memory to survive power cycles
        );

    }

    // DifferentialDrive handles arcade and tank drive mode math for us.
    private final DifferentialDrive drive = new DifferentialDrive(leftMotor, rightMotor);

    // A method we can call outside DriveSubsytem
    public void arcadeDrive(double forward, double rotation) {
        drive.arcadeDrive(-forward, -rotation); // Negative because I inverted the wrong motor...
    }

    // A stop command that we won't use but is good as an example.
    public void stop() {
        drive.arcadeDrive(0, 0);
    }

    public Command drive(CommandXboxController controller) {
        return this.run(() -> {this.arcadeDrive(controller.getLeftY(), controller.getRightX());});
    }
}
