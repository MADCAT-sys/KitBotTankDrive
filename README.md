# KitBot Tank Drive

WPILib command-based Java code for a Kit of Parts tank drivetrain:

- 3 wheels and 2 motors per side (4 motors total)
- PWM motor controllers plugged into the roboRIO
- 1 NI roboRIO, 1 radio
- Xbox controller, arcade drive

## Project layout

```
src/main/java/frc/robot/
├── Main.java                    Entry point (don't edit)
├── Robot.java                   Runs the command scheduler
├── Constants.java               All tunable numbers, one class per category
├── RobotContainer.java          Creates subsystems, controller bindings, auto chooser
├── subsystems/
│   └── drive/
│       └── DriveSubsystem.java  Tank drivetrain (2 motors per side)
└── commands/
    └── Autos.java               Autonomous routines
```

New mechanisms get their own package under `subsystems/` (for example
`subsystems/intake/IntakeSubsystem.java`) and their own constants class in `Constants.java`.

## Wiring (change in `Constants.DriveConstants`)

| Motor         | PWM port |
|---------------|----------|
| Left leader   | 0        |
| Left follower | 1        |
| Right leader  | 2        |
| Right follower| 3        |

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

Open the folder in WPILib VS Code, set your team number with
*WPILib: Set Team Number*, then *WPILib: Deploy Robot Code*.
