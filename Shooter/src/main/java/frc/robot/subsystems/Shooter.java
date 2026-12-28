package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.DeviceId;

public class Shooter extends SubsystemBase{

//飛輪狀態
    public enum FlywheelState {
        Off(0.0),
        Auto(3150.0 / 60.0),
        Home(3500.0 / 60.0);
        //RPS
        public final double rps;

        FlywheelState(double rps) {
            this.rps = rps;
        }
    }
//仰角狀態
    public enum HoodState {
        Default(0.0),
        AutoAim(0.0),
        Home(25.0),
        Shoot(0.0);

        // Degree
        public final double angle;

        HoodState(double angle) {
            this.angle = angle;
        }
    }
//送料狀態
    public enum FeederState {
        Off(0.0),
        Auto(0.0),
        Push(5.0),
        SlowPush(2.5);

        public final double volts;

        FeederState(double volts) {
            this.volts = volts;
        }
    }
    
        private final TalonFX feeder = new TalonFX(9);
        private final TalonFX hood = new TalonFX(10);
        private final TalonFX flywheel_master = new TalonFX(11);
        private final TalonFX flywheel_follower = new TalonFX(12);
        private final PIDController ShooterPIDController = new PIDController(0.315, 0.014, 0);
        private final PIDController FlyWheelPIDController = new PIDController(0.15, 0, 0);

        private FlywheelState flywheelState = FlywheelState.Off;
        private HoodState hoodState = HoodState.Default;
        private FeederState feederState = FeederState.Off;

        public Shooter() {
            // set motor config...q.
            TalonFXConfiguration hood_config = new TalonFXConfiguration();
            TalonFXConfiguration feeder_config = new TalonFXConfiguration();
            TalonFXConfiguration flywheel_main_config = new TalonFXConfiguration();
            TalonFXConfiguration flywheel_follower_config = new TalonFXConfiguration();
    
            hood_config.CurrentLimits
                    .withStatorCurrentLimit(50.0)
                    .withStatorCurrentLimitEnable(true)
                    .withSupplyCurrentLimit(50.0)
                    .withSupplyCurrentLimitEnable(true);
            feeder_config.CurrentLimits
                    .withStatorCurrentLimit(50.0)
                    .withStatorCurrentLimitEnable(true)
                    .withSupplyCurrentLimit(50.0)
                    .withSupplyCurrentLimitEnable(true);
            flywheel_main_config.CurrentLimits
                    .withStatorCurrentLimit(50.0)
                    .withStatorCurrentLimitEnable(true)
                    .withSupplyCurrentLimit(50.0)
                    .withSupplyCurrentLimitEnable(true);
            flywheel_follower_config.CurrentLimits
                    .withStatorCurrentLimit(50.0)
                    .withStatorCurrentLimitEnable(true)
                    .withSupplyCurrentLimit(50.0)
                    .withSupplyCurrentLimitEnable(true);
    
    
            hood_config.DifferentialSensors
                    .withSensorToDifferentialRatio(1.0);
            feeder_config.DifferentialSensors
                    .withSensorToDifferentialRatio(1.0);
            flywheel_main_config.DifferentialSensors
                    .withSensorToDifferentialRatio(1.0);
            flywheel_follower_config.DifferentialSensors
                    .withSensorToDifferentialRatio(1.0);
            
    
            hood_config.MotorOutput
                    .withInverted(InvertedValue.CounterClockwise_Positive)
                    .withNeutralMode(NeutralModeValue.Brake);
            feeder_config.MotorOutput
                    .withInverted(InvertedValue.Clockwise_Positive)
                    .withNeutralMode(NeutralModeValue.Coast);       
            flywheel_main_config.MotorOutput
                    .withInverted(InvertedValue.Clockwise_Positive)
                    .withNeutralMode(NeutralModeValue.Coast);
            flywheel_follower_config.MotorOutput
                    .withInverted(InvertedValue.Clockwise_Positive)
                    .withNeutralMode(NeutralModeValue.Coast);
            
            
            this.hood.getConfigurator().apply(hood_config);
            this.feeder.getConfigurator().apply(feeder_config);
            this.flywheel_master.getConfigurator().apply(flywheel_main_config);
            this.flywheel_follower.getConfigurator().apply(flywheel_follower_config);
    
            this.flywheel_follower.setControl(new com.ctre.phoenix6.controls.Follower(11, MotorAlignmentValue.Opposed));
            
        }
    
        // method 
        public void setHoodPosition(double position) {
            position = Units.degreesToRadians(position);
            double volt = this.ShooterPIDController.calculate(
                    Units.rotationsToRadians(this.hood.getPosition().getValueAsDouble()),position);
            this.hood.setVoltage(volt);
        }
    
        public void setVelocity(double Rps) {
            double currentRps = this.flywheel_master.getVelocity().getValueAsDouble();
            double volt = this.FlyWheelPIDController.calculate(currentRps, Rps);
            this.flywheel_master.setVoltage(volt + 0.14 + (0.12 * Rps));
        }
    
        public void setStates(
            FlywheelState flywheelState,
            HoodState hoodState,
            FeederState feederState
        ) {
                this.flywheelState = flywheelState;
                this.feederState = feederState;
                this.hoodState = hoodState;
        }

        public void stopFlywheel() {
            this.flywheel_master.setVoltage(0);
        }

        public void stopHood() {
            this.hood.setVoltage(0);
        }

    // function
    @Override
    public void periodic() {
        // this.setVelocity(this.flywheelState.rps);
        //this.setHoodPosition(this.hoodState.angle);
        //this.feeder.setVoltage(this.feederState.volts);
        SmartDashboard.putNumber("Flywheel_speed", this.flywheel_master.getVelocity().getValueAsDouble());
        SmartDashboard.putNumber("HoodPosition", this.hood.getPosition().getValueAsDouble());
    }
}
