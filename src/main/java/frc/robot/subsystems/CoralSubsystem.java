package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class CoralSubsystem extends SubsystemBase {
    // Defining motor based on ID and motor type
    private final TalonSRX coralSpitter = new TalonSRX(1);

    // A method we can call to spit coral
    private void spitCoral() {
        coralSpitter.set(TalonSRXControlMode.PercentOutput, -0.5); // Sets the motor speed to negative (backwards) 50%
    }

    /* ### Moved as a command in the commands folder ###
    public Command spitCoral() {
        return this.runEnd(() -> spitCoralMethod(), () -> {coralSpitter.set(TalonSRXControlMode.PercentOutput, 0);});
    }
    */
}