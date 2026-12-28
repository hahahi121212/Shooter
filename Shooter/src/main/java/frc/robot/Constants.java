// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
    public static final int DRIVER_CONTROLLER_PORT = 0;
  }

  public static final class Drive {
        public static final double MAX_SPEED = 0.5;
        public static final double MAX_TURN_SPEED = 0.7;
        public static final double DEADBAND = 0.05;

        public static final boolean FRONT_LEFT_INVERTED = false;
        public static final boolean BACK_LEFT_INVERTED = false;
        public static final boolean FRONT_RIGHT_INVERTED = true;
        public static final boolean BACK_RIGHT_INVERTED = true;
    }

    
    public static final class Shooter {
        public static final double FLYWHEEL_KV = 0.12;
        public static final double FLYWHEEL_KP = 0.3;
        public static final double FLYWHEEL_KS = 0.1;
        public static final boolean FLYWHEEL_FOLLOWER_OPPOSED = true;
        public static final double FLYWHEEL_GEAR_RATIO = 1.0; // motor rotations per flywheel rotation (TODO: confirm)
        public static final double FLYWHEEL_TOLERANCE = 2.0; // rps, needed to start feeding
        public static final double FLYWHEEL_FEED_HOLD_TOLERANCE = 10.0; // rps, allowed drop while feeding

        public static final double HOOD_GEAR_RATIO = 294.0;
        public static final double HOOD_KP = 60.0;
        public static final double HOOD_KD = 0.5;
        public static final double HOOD_KS = 0.1;
        public static final double HOOD_CRUISE_VELOCITY = 1.0;
        public static final double HOOD_ACCELERATION = 4.0;
        public static final double HOOD_TOLERANCE = 1.0; // degree
        public static final double HOOD_MIN_DEG = 0.0;
        public static final double HOOD_MAX_DEG = 30.0;

        public static final boolean FEEDER_INVERTED = true;
        public static final double FEEDER_CURRENT_LIMIT = 40.0;

        public static final double DEFAULT_DISTANCE = 3.0;

        // {distance (m), hood angle (deg)}  TODO: replace with measured data
        public static final double[][] HOOD_ANGLE_TABLE = {
            {1.5, 5.0},
            {3.0, 12.0},
            {4.5, 20.0},
            {6.0, 25.0}
        };

        // {distance (m), flywheel speed (RPM)}  TODO: replace with measured data
        public static final double[][] FLYWHEEL_RPM_TABLE = {
            {1.5, 2800.0},
            {3.0, 3150.0},
            {4.5, 3400.0},
            {6.0, 3700.0}
        };
    }

    
    private Constants() {
    }
}
