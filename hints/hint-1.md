# Hint 1: a nudge

Read the class comment in `SwerveModule.java` and ask yourself a few questions.

- A module can point at the commanded angle, or exactly the opposite way if the wheel runs backwards. Which of the two is the shorter turn from where the module is now?
- The steer encoder counts radians that keep growing every turn, but an angle repeats every full turn. How does the steer controller learn that minus pi and plus pi are neighbours?
- While the module is still turning, the wheel already drives. Should it drive at full speed while it points the wrong way?
- WPILib 2027 can warn you when you ignore the result of a method. Why would a method that changes a speed and an angle return a value instead of changing its own object?
