// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>Constants are grouped into one inner class per subsystem / category so each subsystem only
 * imports what it needs.
 */
public final class Constants {
  private Constants() {}

  /** Driver station / controller constants. */
  public static final class OperatorConstants {
    public static final int kDriverControllerPort = 0;

    /** Stick inputs smaller than this are ignored so the robot doesn't creep. */
    public static final double kDriveDeadband = 0.08;
  }

  /**
   * Kit of Parts tank drivetrain: 3 wheels and 2 motors per side, PWM motor controllers plugged
   * into the roboRIO's PWM header.
   */
  public static final class DriveConstants {
    // roboRIO PWM ports. Change these to match how your robot is wired.
    public static final int kLeftLeaderPort = 0;
    public static final int kLeftFollowerPort = 1;
    public static final int kRightLeaderPort = 2;
    public static final int kRightFollowerPort = 3;

    // One side has to be inverted so that "forward" drives both sides forward.
    public static final boolean kLeftInverted = false;
    public static final boolean kRightInverted = true;

    /** Scales all teleop output (1.0 = full speed). Lower it while learning to drive. */
    public static final double kMaxOutput = 1.0;
  }

  /** Autonomous routine constants. */
  public static final class AutoConstants {
    public static final double kDriveForwardSpeed = 0.5;
    public static final double kDriveForwardSeconds = 2.0;
  }
}
