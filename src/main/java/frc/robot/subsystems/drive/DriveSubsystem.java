// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.drive;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;
import java.util.function.DoubleSupplier;

/**
 * Kit of Parts tank (differential) drivetrain.
 *
 * <p>Each side has two motors on PWM motor controllers. The follower on each side copies its
 * leader, so the rest of the code only talks to the two leaders through {@link DifferentialDrive}.
 *
 * <p>If your controllers aren't SPARK MAXes, swap {@code PWMSparkMax} for the matching WPILib PWM
 * class: {@code Spark}, {@code VictorSP}, {@code PWMVictorSPX}, {@code PWMTalonSRX}, or {@code
 * Talon}. Nothing else needs to change.
 */
public class DriveSubsystem extends SubsystemBase {
  private final PWMSparkMax m_leftLeader = new PWMSparkMax(DriveConstants.kLeftLeaderPort);
  private final PWMSparkMax m_leftFollower = new PWMSparkMax(DriveConstants.kLeftFollowerPort);
  private final PWMSparkMax m_rightLeader = new PWMSparkMax(DriveConstants.kRightLeaderPort);
  private final PWMSparkMax m_rightFollower = new PWMSparkMax(DriveConstants.kRightFollowerPort);

  private final DifferentialDrive m_drive;

  /** Creates a new DriveSubsystem. */
  public DriveSubsystem() {
    // Followers mirror their leader (including its inversion).
    m_leftLeader.addFollower(m_leftFollower);
    m_rightLeader.addFollower(m_rightFollower);

    m_leftLeader.setInverted(DriveConstants.kLeftInverted);
    m_rightLeader.setInverted(DriveConstants.kRightInverted);

    m_drive = new DifferentialDrive(m_leftLeader, m_rightLeader);
    m_drive.setMaxOutput(DriveConstants.kMaxOutput);
  }

  /**
   * Drives the robot with arcade controls.
   *
   * @param forward forward speed, -1.0 to 1.0 (positive is forward)
   * @param rotation turn speed, -1.0 to 1.0 (positive is counter-clockwise)
   */
  public void arcadeDrive(double forward, double rotation) {
    m_drive.arcadeDrive(forward, rotation);
  }

  /** Stops both sides of the drivetrain. */
  public void stop() {
    m_drive.stopMotor();
  }

  /**
   * Command that drives with arcade controls for as long as it runs. Used as the default command
   * in teleop.
   *
   * @param forward supplier of forward speed (positive is forward)
   * @param rotation supplier of turn speed (positive is counter-clockwise)
   * @return the drive command
   */
  public Command arcadeDriveCommand(DoubleSupplier forward, DoubleSupplier rotation) {
    return run(() -> arcadeDrive(forward.getAsDouble(), rotation.getAsDouble()))
        .withName("ArcadeDrive");
  }

  /**
   * Command that drives straight at a fixed speed for a set time, then stops.
   *
   * @param speed forward speed, -1.0 to 1.0
   * @param seconds how long to drive
   * @return the drive command
   */
  public Command driveForTimeCommand(double speed, double seconds) {
    return run(() -> arcadeDrive(speed, 0.0))
        .withTimeout(seconds)
        .finallyDo(this::stop)
        .withName("DriveForTime");
  }
}
