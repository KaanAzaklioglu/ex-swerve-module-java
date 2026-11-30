# Hint 2: the classes and what each does

- `SimpleMotorFeedforward(ks, kv, ka)` turns a wheel speed in metres per second into the volts that hold it. `calculate(speed)` is all you need for the drive.
- `PIDController` turns a measured value and a goal into a correction. Build one for the wheel speed (feed it `driveEncoder.getRate()`) and one for the steer angle (feed it the angle in radians).
- `enableContinuousInput(-Math.PI, Math.PI)` on the steer controller tells it that the input wraps around, so it always takes the short way to the goal.
- `Rotation2d` holds an angle. `new Rotation2d(radians)` wraps the steer encoder reading. `getRadians()` gives it back between minus pi and plus pi.
- `SwerveModuleVelocity.optimize(currentAngle)` returns a new object: if the turn would be more than a quarter turn, it flips the speed and turns the angle by half a turn instead. The object you call it on does not change.
- `SwerveModuleVelocity.cosineScale(currentAngle)` returns a new object whose speed is shrunk by the cosine of the angle error. While the module still points the wrong way the wheel drives gently, and at full speed once it points right.
- `velocity` and `angle` are public fields of the object that comes back.
