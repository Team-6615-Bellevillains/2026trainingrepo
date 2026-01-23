// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.DefaultDrive;
import frc.robot.commands.TurnToAprilTag;
import frc.robot.commands.SpitCoral;
import frc.robot.subsystems.CoralSubsystem;
import frc.robot.subsystems.DriveSubsystem;

public class RobotContainer {
  // Defining Subsystems
  private final DriveSubsystem drive = new DriveSubsystem();
  private final CoralSubsystem coralSpitter = new CoralSubsystem();
  private final CommandXboxController driverController = new CommandXboxController(0);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    // Drive Command
    drive.setDefaultCommand(DefaultDrive.create(drive, driverController));

    // Spit Coral Command
    driverController.a().whileTrue(SpitCoral.create(coralSpitter));

    // Autoalign Command
    driverController.b().whileTrue(TurnToAprilTag.create(drive));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
