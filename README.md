# KitBot Tank Drive

WPILib **2026** Java code (TimedRobot, single `Robot.java`) for a Kit of Parts tank drivetrain,
driven with **arcade controls**:

- 3 wheels and 2 motors per side (4 motors total)
- Victor SPX motor controllers on the CAN bus
- 1 NI roboRIO, 1 radio
- Xbox controller

## Project layout

```
src/main/java/frc/robot/
├── Main.java    Entry point (don't edit)
└── Robot.java   Motors, drivetrain, controller, auto chooser, teleop driving
vendordeps/
├── WPILibNewCommands.json
├── Phoenix5-frc2026-latest.json   CTRE library for the Victor SPX
└── Phoenix6-frc2026-latest.json   Required by Phoenix 5
```

## Wiring

| Motor controller | CAN ID | Side  |
|------------------|--------|-------|
| Victor SPX       | 22     | Left  |
| Victor SPX       | 23     | Left  |
| Victor SPX       | 20     | Right |
| Victor SPX       | 21     | Right |

The right side is inverted (`rightMotors.setInverted(true)`) so both sides drive forward
together. If the robot spins in place when you push forward, move that line to `leftMotors`.
If it drives backwards, invert both sides.

## Controls

| Input          | Action               |
|----------------|----------------------|
| Left stick Y   | Drive forward / back |
| Right stick X  | Turn left / right    |

Small stick movements (under 8%) are ignored so the robot doesn't creep.

## Autonomous

Pick from **Auto choices** on the dashboard. Both options ("Default Auto" and "My Auto") are
empty placeholders: add code to the matching `case` in `autonomousPeriodic()`.

## Building and deploying

Open the folder in **WPILib VS Code 2026**, set your team number with
*WPILib: Set Team Number*, then *WPILib: Deploy Robot Code*. The roboRIO needs the 2026 image
and the driver station needs the 2026 FRC Game Tools.

Earlier versions of this project (command-based PWM 2022, single-file 2025) are in the git history.
