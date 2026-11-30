// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * Ports and the numbers you tune. The physical module (motors, gearing, wheel) is simulated by the grader, not by
 * this project; its data sheet is in README.md. Speeds are in metres per second and angles in radians, with 0
 * pointing along the robot and a positive angle turning the module counter-clockwise seen from above.
 */
public class Constants {
  public static final int DRIVE_MOTOR_PORT = 0;
  public static final int STEER_MOTOR_PORT = 1;
  public static final int DRIVE_ENCODER_A_CHANNEL = 0;
  public static final int DRIVE_ENCODER_B_CHANNEL = 1;
  public static final int STEER_ENCODER_A_CHANNEL = 2;
  public static final int STEER_ENCODER_B_CHANNEL = 3;
  public static final int JOYSTICK_PORT = 0;

  /** Wheel radius from the data sheet, in metres. */
  public static final double WHEEL_RADIUS_M = 0.0508;

  // Published drive feedforward numbers (they match the data sheet in README.md). The drive works in metres.
  public static final double SWERVE_MODULE_KS = 0.0; // volts (V)
  public static final double SWERVE_MODULE_KG = 0.0; // volts (V); a wheel on the floor has no gravity term
  public static final double SWERVE_MODULE_KV = 2.637; // volts per metre per second (V/(m/s))
  public static final double SWERVE_MODULE_KA = 0.108; // volts per metre per second squared (V/(m/s^2))

  // Published steer feedforward numbers (optional: a position loop with P and D is enough). Radians.
  public static final double STEER_KV = 0.477; // volts per radian per second (V/(rad/s))
  public static final double STEER_KA = 0.040; // volts per radian per second squared (V/(rad/s^2))

  // Numbers you are expected to tune.
  public static final double DRIVE_KP = 1.0; // volts per m/s of wheel speed error
  public static final double STEER_KP = 5.0; // volts per radian of steer error: how hard feedback pushes
  public static final double STEER_KD = 0.2; // volts per rad/s of error rate: damps the turn (too little and the module rings)

  /** Speed and angle the scaffolding Robot class asks for while the trigger is held. */
  public static final double SETPOINT_MPS = 2.0;
  public static final double SETPOINT_ANGLE_RAD = 2.4;

  // distance per pulse = (distance per revolution) / (pulses per revolution)
  // The drive encoder sits on the wheel shaft: one revolution is 2 * Pi * radius metres of travel.
  public static final double DRIVE_ENCODER_M_PER_PULSE = 2.0 * Math.PI * WHEEL_RADIUS_M / 4096;
  // The steer encoder sits on the steer axis: one revolution is 2 * Pi radians.
  public static final double STEER_ENCODER_RAD_PER_PULSE = 2.0 * Math.PI / 4096;
}
