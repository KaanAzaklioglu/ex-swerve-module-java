// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants;
import org.wpilib.drivers.motor.PWMSparkMax;
import org.wpilib.hardware.rotation.Encoder;
import org.wpilib.math.kinematics.SwerveModuleVelocity;

/**
 * Swerve module subsystem. Your job: fill in the four TODO markers below so the module turns to the commanded
 * direction by the shortest way and drives at the commanded speed. The drive encoder reports metres and metres per
 * second; the steer encoder reports radians. Run {@code ./gradlew test} for a quick check and {@code ./gradlew
 * grade} for a score.
 *
 * <p>In WPILib 2027 {@code SwerveModuleVelocity.optimize} and {@code cosineScale} do not change the object you call
 * them on: each returns a new object, and you must use that one.
 */
public class SwerveModule implements AutoCloseable {
  // TODO(1) Build the controllers: a SimpleMotorFeedforward for the drive from SWERVE_MODULE_KS,
  //         SWERVE_MODULE_KV and SWERVE_MODULE_KA, a PIDController for the drive wheel speed (DRIVE_KP) and a
  //         PIDController for the steer angle (STEER_KP and STEER_KD). Keep all three in fields here. Tell the steer
  //         controller that its input wraps around: enableContinuousInput(-Math.PI, Math.PI).

  private final Encoder driveEncoder =
      new Encoder(Constants.DRIVE_ENCODER_A_CHANNEL, Constants.DRIVE_ENCODER_B_CHANNEL);
  private final Encoder steerEncoder =
      new Encoder(Constants.STEER_ENCODER_A_CHANNEL, Constants.STEER_ENCODER_B_CHANNEL);
  private final PWMSparkMax driveMotor = new PWMSparkMax(Constants.DRIVE_MOTOR_PORT);
  private final PWMSparkMax steerMotor = new PWMSparkMax(Constants.STEER_MOTOR_PORT);

  /** Subsystem constructor. */
  public SwerveModule() {
    // The drive encoder reports metres; the steer encoder reports radians.
    driveEncoder.setDistancePerPulse(Constants.DRIVE_ENCODER_M_PER_PULSE);
    steerEncoder.setDistancePerPulse(Constants.STEER_ENCODER_RAD_PER_PULSE);
  }

  /**
   * Run the control loop for one 20 ms step. The grader calls this every step with a new SwerveModuleVelocity: the
   * wheel speed in metres per second and the module angle as a Rotation2d.
   *
   * @param desired the commanded wheel speed and module angle
   */
  public void setDesired(SwerveModuleVelocity desired) {
    // TODO(2) Read the current steer angle from the steer encoder (radians) and wrap it in a Rotation2d.

    // TODO(3) Ask the desired state to optimize itself for the current angle, then to cosine-scale itself, and keep
    //         the objects that come back. (They are new objects; the original is unchanged.)

    // TODO(4) Compute the drive volts (feedforward for the optimized speed plus the speed feedback) and the steer
    //         volts (the steer controller at the current angle and the optimized angle). Send each with
    //         setVoltage(...).

    // Placeholder so the project compiles: commands 0 volts until you finish the last step.
    driveMotor.setVoltage(0.0);
    steerMotor.setVoltage(0.0);
  }

  /** Stop both motor outputs. */
  public void stop() {
    driveMotor.setThrottle(0.0);
    steerMotor.setThrottle(0.0);
  }

  /** Already done for you: frees both motors and both encoders so the grader can build a fresh SwerveModule. */
  @Override
  public void close() {
    driveEncoder.close();
    steerEncoder.close();
    driveMotor.close();
    steerMotor.close();
  }
}
