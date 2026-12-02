// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.subsystems.drive.DriveSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // Subsystems
  private final DriveSubsystem m_drive = new DriveSubsystem();

  // Operator interface
  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  // Autonomous selector, shown on SmartDashboard / Shuffleboard / Elastic
  private final SendableChooser<Command> m_autoChooser = new SendableChooser<>();

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    configureDefaultCommands();
    configureBindings();
    configureAutos();
  }

  /** Commands that run on a subsystem whenever nothing else is using it. */
  private void configureDefaultCommands() {
    // Arcade drive: left stick Y drives forward/back, right stick X turns.
    // Xbox sticks read negative when pushed forward/left, so both are negated.
    m_drive.setDefaultCommand(
        m_drive.arcadeDriveCommand(
            () -> -MathUtil.applyDeadband(
                m_driverController.getLeftY(), OperatorConstants.kDriveDeadband),
            () -> -MathUtil.applyDeadband(
                m_driverController.getRightX(), OperatorConstants.kDriveDeadband)));
  }

  /** Button -> command mappings. Add mechanism buttons here as the robot grows. */
  private void configureBindings() {}

  /** Registers autonomous routines with the dashboard chooser. */
  private void configureAutos() {
    m_autoChooser.setDefaultOption("Drive Forward", Autos.driveForward(m_drive));
    m_autoChooser.addOption("Do Nothing", Autos.doNothing());
    SmartDashboard.putData("Auto Chooser", m_autoChooser);
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return m_autoChooser.getSelected();
  }
}
