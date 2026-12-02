// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.drive;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DriveConstants;

/**
 * Kit of Parts tank (differential) drivetrain.
 *
 * <p>Each side has two motors on PWM motor controllers, grouped with a {@link
 * MotorControllerGroup} so both motors on a side always get the same output.
 *
 * <p>If your controllers aren't SPARK MAXes, swap {@code PWMSparkMax} for the matching WPILib PWM
 * class: {@code Spark}, {@code VictorSP}, {@code PWMVictorSPX}, {@code PWMTalonSRX}, or {@code
 * Talon}. Nothing else needs to change.
 */
public class DriveSubsystem extends SubsystemBase {
  // The motors on the left side of the drive.
  private final MotorControllerGroup m_leftMotors =
      new MotorControllerGroup(
          new PWMSparkMax(DriveConstants.kLeftMotor1Port),
          new PWMSparkMax(DriveConstants.kLeftMotor2Port));

  // The motors on the right side of the drive.
  private final MotorControllerGroup m_rightMotors =
      new MotorControllerGroup(
          new PWMSparkMax(DriveConstants.kRightMotor1Port),
          new PWMSparkMax(DriveConstants.kRightMotor2Port));

  // The robot's drive
  private final DifferentialDrive m_drive = new DifferentialDrive(m_leftMotors, m_rightMotors);

  /** Creates a new DriveSubsystem. */
  public DriveSubsystem() {
    // Starting in 2022, DifferentialDrive no longer inverts the right side for you.
    // One side has to be inverted so that "forward" drives both sides forward.
    m_leftMotors.setInverted(DriveConstants.kLeftInverted);
    m_rightMotors.setInverted(DriveConstants.kRightInverted);

    m_drive.setMaxOutput(DriveConstants.kMaxOutput);
  }

  /**
   * Drives the robot using arcade controls.
   *
   * @param fwd the commanded forward movement, -1.0 to 1.0 (positive is forward)
   * @param rot the commanded rotation, -1.0 to 1.0 (positive is clockwise)
   */
  public void arcadeDrive(double fwd, double rot) {
    m_drive.arcadeDrive(fwd, rot);
  }

  /** Stops both sides of the drivetrain. */
  public void stop() {
    m_drive.stopMotor();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
