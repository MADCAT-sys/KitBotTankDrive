// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.auto.DriveForwardAuto;
import frc.robot.commands.drive.ArcadeDrive;
import frc.robot.subsystems.drive.DriveSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems
  private final DriveSubsystem m_robotDrive = new DriveSubsystem();

  // The driver's controller
  private final XboxController m_driverController =
      new XboxController(OperatorConstants.kDriverControllerPort);

  // A chooser for autonomous commands
  private final SendableChooser<Command> m_chooser = new SendableChooser<>();

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the button bindings
    configureButtonBindings();

    // Configure default commands
    // Arcade drive: left stick Y drives forward/back, right stick X turns.
    // Xbox stick Y reads negative when pushed forward, so it is negated.
    m_robotDrive.setDefaultCommand(
        new ArcadeDrive(
            m_robotDrive,
            () -> -MathUtil.applyDeadband(
                m_driverController.getLeftY(), OperatorConstants.kDriveDeadband),
            () -> MathUtil.applyDeadband(
                m_driverController.getRightX(), OperatorConstants.kDriveDeadband)));

    // Add commands to the autonomous command chooser
    m_chooser.setDefaultOption("Drive Forward", new DriveForwardAuto(m_robotDrive));
    m_chooser.addOption("Do Nothing", new InstantCommand());

    // Put the chooser on the dashboard
    SmartDashboard.putData("Auto Chooser", m_chooser);
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * JoystickButton}.
   */
  private void configureButtonBindings() {
    // Add mechanism buttons here as the robot grows, for example:
    // new JoystickButton(m_driverController, XboxController.Button.kA.value)
    //     .whenPressed(new SomeCommand(m_someSubsystem));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return m_chooser.getSelected();
  }
}
