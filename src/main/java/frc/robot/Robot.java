// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;
import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.math.MathUtil;

/**
 * The methods in this class are called automatically corresponding to each
 * mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the
 * package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {
  private static final String kDefaultAuto = "Default";
  private static final String kCustomAuto = "My Auto";
  private String m_autoSelected;
  private final SendableChooser<String> m_chooser = new SendableChooser<>();

  // Stick movement smaller than this is ignored so the robot doesn't creep.
  private static final double kDeadband = 0.08;

  // Victor SPX motor controllers on the CAN bus (CAN IDs 20-23).
  // 22 and 23 are the robot's left side, 20 and 21 are the right side
  // (the same sides the left and right sticks drove in the tank drive version).
  private final WPI_VictorSPX motor20 = new WPI_VictorSPX(20);
  private final WPI_VictorSPX motor21 = new WPI_VictorSPX(21);
  private final WPI_VictorSPX motor22 = new WPI_VictorSPX(22);
  private final WPI_VictorSPX motor23 = new WPI_VictorSPX(23);

  private final MotorControllerGroup leftMotors = new MotorControllerGroup(motor22, motor23);
  private final MotorControllerGroup rightMotors = new MotorControllerGroup(motor20, motor21);
  private final DifferentialDrive drive = new DifferentialDrive(leftMotors, rightMotors);

  private final XboxController controller = new XboxController(0);

  /**
   * This function is run when the robot is first started up and should be used
   * for any
   * initialization code.
   */
  public Robot() {
    m_chooser.setDefaultOption("Default Auto", kDefaultAuto);
    m_chooser.addOption("My Auto", kCustomAuto);
    SmartDashboard.putData("Auto choices", m_chooser);

    // The right side motors are mounted facing the opposite way, so they have to
    // spin backwards for the robot to drive forward. If the robot spins in place
    // when you push forward, move this line to leftMotors instead.
    rightMotors.setInverted(true);
  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items
   * like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>
   * This runs after the mode specific periodic functions, but before LiveWindow
   * and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
  }

  /**
   * This autonomous (along with the chooser code above) shows how to select
   * between different
   * autonomous modes using the dashboard. The sendable chooser code works with
   * the Java
   * SmartDashboard. If you prefer the LabVIEW Dashboard, remove all of the
   * chooser code and
   * uncomment the getString line to get the auto name from the text box below the
   * Gyro
   *
   * <p>
   * You can add additional auto modes by adding additional comparisons to the
   * switch structure
   * below with additional strings. If using the SendableChooser make sure to add
   * them to the
   * chooser code above as well.
   */
  @Override
  public void autonomousInit() {
    m_autoSelected = m_chooser.getSelected();
    // m_autoSelected = SmartDashboard.getString("Auto Selector", kDefaultAuto);
    System.out.println("Auto selected: " + m_autoSelected);
  }

  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {
    switch (m_autoSelected) {
      case kCustomAuto:
        // Put custom auto code here
        break;
      case kDefaultAuto:
      default:
        // Put default auto code here
        break;
    }
  }

  /** This function is called once when teleop is enabled. */
  @Override
  public void teleopInit() {
  }

  /** This function is called periodically during operator control. */
  @Override
  public void teleopPeriodic() {
    // Arcade drive: left stick forward/back drives, right stick left/right turns.
    // Both values are flipped because the Xbox stick reads negative when pushed
    // forward and positive when pushed right, but DifferentialDrive wants
    // positive = drive forward and positive rotation = turn left.
    double forward = -MathUtil.applyDeadband(controller.getLeftY(), kDeadband);
    double rotation = -MathUtil.applyDeadband(controller.getRightX(), kDeadband);
    drive.arcadeDrive(forward, rotation);
  }

  /** This function is called once when the robot is disabled. */
  @Override
  public void disabledInit() {
  }

  /** This function is called periodically when disabled. */
  @Override
  public void disabledPeriodic() {
  }

  /** This function is called once when test mode is enabled. */
  @Override
  public void testInit() {
  }

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {
  }

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {
  }

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {
  }
}
