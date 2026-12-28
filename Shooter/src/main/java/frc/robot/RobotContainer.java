package frc.robot;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.commands.DriveCmd;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.Shooter;

public class RobotContainer {
    private final XboxController driveController = new XboxController(0);
    private final DriveSubsystem driveSubsystem = new DriveSubsystem();
    private final Shooter shooter = new Shooter();

    public RobotContainer() {
        this.driveSubsystem.setDefaultCommand(new DriveCmd(driveSubsystem, driveController));
        configureBindings();
    }

    private void configureBindings() {
        new Trigger(this.driveController::getAButton)
            .whileTrue(Commands.runEnd(() -> this.shooter.setVelocity(15), () -> this.shooter.stopFlywheel(), this.shooter));
        new Trigger(this.driveController::getBButton)
            .whileTrue(Commands.runEnd(() -> this.shooter.setHoodPosition(200.0), () -> this.shooter.stopHood(), this.shooter));
    }

    public Command getAutonomousCommand() {
        return null;
    }
}