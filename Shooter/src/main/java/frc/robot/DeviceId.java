package frc.robot;

public final class DeviceId {
    public static final class DriveMotor {
        public static final int FRONT_LEFT = 1;
        public static final int BACK_LEFT = 2;
        public static final int FRONT_RIGHT = 3;
        public static final int BACK_RIGHT = 4;

        //public static final boolean FRONT_LEFT_INVERTED = false;
        //public static final boolean BACK_LEFT_INVERTED = false;
        //public static final boolean FRONT_RIGHT_INVERTED = true;
        //public static final boolean BACK_RIGHT_INVERTED = true;
    }
    public static final class ShooterMotor {
        public static final int FEEDER = 9;
        public static final int HOOD = 10;
        public static final int FLYWHEEL_MAIN = 11;
        public static final int FLYWHEEL_FOLLOWER = 12;
    }

    private DeviceId() {}
}
