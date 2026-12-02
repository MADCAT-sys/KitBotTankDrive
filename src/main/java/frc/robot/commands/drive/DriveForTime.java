// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.drive;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.CommandBase;
import frc.robot.subsystems.drive.DriveSubsystem;

/** Drives straight at a fixed speed for a set amount of time, then stops. */
public class DriveForTime extends CommandBase {
  private final DriveSubsystem m_drive;
  private final double m_speed;
  private final double m_seconds;
  private final Timer m_timer = new Timer();

  /**
   * Creates a new DriveForTime.
   *
   * @param drive The drive subsystem this command will run on
   * @param speed The speed to drive at, -1.0 to 1.0
   * @param seconds How long to drive, in seconds
   */
  public DriveForTime(DriveSubsystem drive, double speed, double seconds) {
    m_drive = drive;
    m_speed = speed;
    m_seconds = seconds;
    addRequirements(m_drive);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_timer.reset();
    m_timer.start();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    m_drive.arcadeDrive(m_speed, 0.0);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    m_drive.stop();
    m_timer.stop();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return m_timer.hasElapsed(m_seconds);
  }
}
