package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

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
    
    /*
     * Here we initialize our left and right motor.
     * 
     * private: this class is the only class that can see it
     * final: nothing can change this variable except itself
     * PWMSparkMax: interfaces with the sparkmax motors based on id
     */
    private final SparkMax leftMotor = new SparkMax(2, MotorType.kBrushed);
    private final SparkMax rightMotor = new SparkMax(1, MotorType.kBrushed);

    /*
     * When we intialize our class by making an object, this will be called
     * Here we invert the right motor so that it can turn the correct direction.
     */
    public DriveSubsystem() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.inverted(true);  // mark this side inverted

        rightMotor.configure(
            config,
            ResetMode.kResetSafeParameters, 
            PersistMode.kPersistParameters
        );
    }

    /*
     * DifferentialDrive handles arcade and tank drive mode math for us
     */
    private final DifferentialDrive drive = new DifferentialDrive(leftMotor, rightMotor);

    /*
     * Here we define arcadeDrive which will tell the robot how to move for
     * given forward and rotation values. As said previously, the DifferentialDrive
     * object allows us to not have to worry at all about the motor math!
     */
    public void arcadeDrive(double forward, double rotation) {
        drive.arcadeDrive(-forward, -rotation);
    }

    /*
     * A defined stop command for when we aren't trying to move. If we don't have
     * this defined, the robot may continue to move based on the last values passed to
     * it instead of stopping.
     */
    public void stop() {
        drive.arcadeDrive(0, 0);
    }
}
