// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Constants.AutoConstants;
import frc.robot.subsystems.drive.DriveSubsystem;

/** Static factories for autonomous routines. */
public final class Autos {
  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }

  /** Drives straight forward (e.g. to leave the starting zone), then stops. */
  public static Command driveForward(DriveSubsystem drive) {
    return drive
        .driveForTimeCommand(AutoConstants.kDriveForwardSpeed, AutoConstants.kDriveForwardSeconds)
        .withName("Drive Forward");
  }

  /** Does nothing. Useful when a teammate needs the space. */
  public static Command doNothing() {
    return Commands.none().withName("Do Nothing");
  }
}
