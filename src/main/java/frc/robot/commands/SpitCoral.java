package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.RunCommand;
import frc.robot.subsystems.CoralSubsystem;

public class DefaultDrive {
    // Creating a method of type RunCommand which can store the
    // Lamda expression of our commands for us.
    public static RunCommand create(CoralSubsystem spitter) {
        return new RunCommand(
            () -> drive.spitCoral(),
            spitter
        );
    }
}