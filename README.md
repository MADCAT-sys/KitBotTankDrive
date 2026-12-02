# KitBot Tank Drive

WPILib **2022** command-based Java code for a Kit of Parts tank drivetrain
(GradleRIO 2022.4.1, Java 11, WPILib VS Code 2022):

- 3 wheels and 2 motors per side (4 motors total)
- PWM motor controllers plugged into the roboRIO
- 1 NI roboRIO, 1 radio
- Xbox controller, arcade drive

## Project layout

```
src/main/java/frc/robot/
├── Main.java                      Entry point (don't edit)
├── Robot.java                     Runs the command scheduler
├── Constants.java                 All tunable numbers, one class per category
├── RobotContainer.java            Creates subsystems, controller bindings, auto chooser
├── subsystems/
│   └── drive/
│       └── DriveSubsystem.java    Tank drivetrain (MotorControllerGroup per side)
└── commands/
    ├── drive/
    │   ├── ArcadeDrive.java       Default teleop drive command
    │   └── DriveForTime.java      Drive straight for N seconds
    └── auto/
        └── DriveForwardAuto.java  Autonomous routine
```

New mechanisms get their own package under `subsystems/` and `commands/` (for example
`subsystems/intake/IntakeSubsystem.java` and `commands/intake/RunIntake.java`) and their own
constants class in `Constants.java`.

## Wiring (change in `Constants.DriveConstants`)

| Motor         | PWM port |
|---------------|----------|
| Left motor 1  | 0        |
| Left motor 2  | 1        |
| Right motor 1 | 2        |
| Right motor 2 | 3        |

The code uses `PWMSparkMax`. If your controllers are a different type, swap the class in
`DriveSubsystem.java` for `Spark`, `VictorSP`, `PWMVictorSPX`, `PWMTalonSRX`, or `Talon`.

If a side drives backwards, flip `kLeftInverted` / `kRightInverted`.

## Controls

| Input          | Action               |
|----------------|----------------------|
| Left stick Y   | Drive forward / back |
| Right stick X  | Turn                 |

## Autonomous

Pick from **Auto Chooser** on the dashboard:

- **Drive Forward** (default): drives forward at half speed for 2 seconds
- **Do Nothing**

## Building and deploying

Open the folder in **WPILib VS Code 2022**, set your team number with
*WPILib: Set Team Number*, then *WPILib: Deploy Robot Code*. The roboRIO needs the 2022 image
and the driver station needs the 2022 FRC Game Tools.

`settings.gradle` adds WPILib's `ex-gradle` Maven mirror because GradleRIO 2022 depends on a
library that was only published on JCenter, which has since shut down.
