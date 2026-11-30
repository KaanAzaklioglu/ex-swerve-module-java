// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

import frc.robot.subsystems.SwerveModule;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.kinematics.SwerveModuleVelocity;
import org.wpilib.simulation.PWMMotorControllerSim;

/**
 * Visible smoke tests. They are a quick check before you ask for a score: the robot builds, the outputs are real
 * numbers, the hardware is released on close(), and the drive motor is being driven.
 */
class SwerveModuleSmokeTest {
  @Test
  void robotConstructsAndCloses() {
    HAL.initialize();
    Robot robot = assertDoesNotThrow(() -> new Robot());
    assertDoesNotThrow(robot::close);
  }

  @Test
  void outputsAreFiniteForAStandstill() {
    HAL.initialize();
    try (SwerveModule module = new SwerveModule()) {
      module.setDesired(new SwerveModuleVelocity(0.0, Rotation2d.ZERO));
      double drive = new PWMMotorControllerSim(Constants.DRIVE_MOTOR_PORT).getThrottle();
      double steer = new PWMMotorControllerSim(Constants.STEER_MOTOR_PORT).getThrottle();
      assertTrue(Double.isFinite(drive) && Double.isFinite(steer), "The motor outputs must be finite numbers.");
    }
  }

  @Test
  void constructCloseConstructAgain() {
    HAL.initialize();
    // If close() forgets a motor or an encoder, the second construction fails because the port is still in use.
    SwerveModule first = assertDoesNotThrow(() -> new SwerveModule());
    assertDoesNotThrow(first::close);
    SwerveModule second =
        assertDoesNotThrow(
            () -> new SwerveModule(),
            "Building a second SwerveModule failed: close() must release both motors and both encoders.");
    assertDoesNotThrow(second::close);
  }

  @Test
  void driveMotorIsDrivenTowardTheDesiredSpeed() {
    HAL.initialize();
    try (SwerveModule module = new SwerveModule()) {
      module.setDesired(new SwerveModuleVelocity(1.0, Rotation2d.ZERO));
      double throttle = new PWMMotorControllerSim(Constants.DRIVE_MOTOR_PORT).getThrottle();
      assertTrue(
          throttle > 0.0,
          "TODO 4: the drive motor is not being driven yet. Add the feedforward and the speed feedback and send the"
              + " sum with driveMotor.setVoltage(...).");
    }
  }
}
