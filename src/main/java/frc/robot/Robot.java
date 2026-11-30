// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.SwerveModule;
import org.wpilib.driverstation.Joystick;
import org.wpilib.framework.TimedRobot;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.kinematics.SwerveModuleVelocity;

/**
 * Scaffolding robot: hold the trigger to ask the module for the setpoint speed and angle, release it to stop with the
 * wheels pointing forward. The grader does not use this class; it drives your SwerveModule class directly.
 */
public class Robot extends TimedRobot {
  private final Joystick joystick = new Joystick(Constants.JOYSTICK_PORT);
  private final SwerveModule module = new SwerveModule();

  public Robot() {}

  @Override
  public void teleopPeriodic() {
    if (joystick.getTrigger()) {
      module.setDesired(
          new SwerveModuleVelocity(Constants.SETPOINT_MPS, new Rotation2d(Constants.SETPOINT_ANGLE_RAD)));
    } else {
      module.setDesired(new SwerveModuleVelocity(0.0, Rotation2d.ZERO));
    }
  }

  @Override
  public void disabledInit() {
    module.stop();
  }

  @Override
  public void close() {
    module.close();
    super.close();
  }
}
