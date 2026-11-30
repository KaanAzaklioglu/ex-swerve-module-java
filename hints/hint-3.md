# Hint 3: pseudo-code

Pseudo-code for `setDesired`. Plain steps, no gains: finding good values is your job.

1. Read the steer encoder (radians) and wrap it in a `Rotation2d`: this is the current angle.
2. Ask the desired state to optimize itself for the current angle. Keep the object that comes back; the original is not changed.
3. Ask that optimized object to cosine-scale itself for the current angle. Keep the object that comes back again.
4. Drive volts: the feedforward for the scaled speed, plus the speed controller's output (measured wheel speed against the scaled speed).
5. Steer volts: the steer controller's output (current angle in radians against the optimized angle in radians). The controller already knows the input wraps.
6. Send each voltage to its own motor with `setVoltage`.

Then tune: raise or lower the feedback gains one at a time and read the tips in the score table. If the module turns the wrong way, check the sign of the steer volts.
