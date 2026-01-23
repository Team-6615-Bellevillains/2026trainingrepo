package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class CoralSubsystem extends SubsystemBase {
    private final TalonSRX coralSpitter = new TalonSRX(1);

    public CoralSubsystem() {

    }

    private void spitCoralMethod() {
        coralSpitter.set(TalonSRXControlMode.PercentOutput, -0.5);
    }

    public Command spitCoral() {
        return this.runEnd(() -> spitCoralMethod(), () -> {coralSpitter.set(TalonSRXControlMode.PercentOutput, 0);});
    }

}