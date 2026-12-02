// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.auto;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.Constants.AutoConstants;
import frc.robot.commands.drive.DriveForTime;
import frc.robot.subsystems.drive.DriveSubsystem;

/** Autonomous routine that drives forward out of the starting area, then stops. */
public class DriveForwardAuto extends SequentialCommandGroup {
  /**
   * Creates a new DriveForwardAuto.
   *
   * @param drive The drive subsystem this command will run on
   */
  public DriveForwardAuto(DriveSubsystem drive) {
    addCommands(
        new DriveForTime(drive, AutoConstants.kDriveForwardSpeed, AutoConstants.kDriveForwardSeconds));
  }
}
