package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.DriveSubsystem;

public class DefaultDrive {
    public static RunCommand create(
        DriveSubsystem drive,
        CommandXboxController controller
    ) {
        return new RunCommand(
            () -> drive.arcadeDrive(controller.getLeftY(), controller.getRightX()),
            drive
        );
    }
}
