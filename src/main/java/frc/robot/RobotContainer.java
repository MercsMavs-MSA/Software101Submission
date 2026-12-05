package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import frc.robot.subsystems.ArmPivot;

public class RobotContainer {

    // Create the arm
    private final ArmPivot armPivot = new ArmPivot();

    // Create the Xbox controller
    private final CommandXboxController controller =
        new CommandXboxController(0);

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {

        // Hold A = move arm up
        // Release A = return arm to starting position
        controller.a()
            .whileTrue(
                new RunCommand(
                    () -> armPivot.moveUp(),
                    armPivot
                )
            )
            .onFalse(
                new InstantCommand(
                    () -> armPivot.returnToStart(),
                    armPivot
                )
            );
    }

    public Command getAutonomousCommand() {
        return null;
    }
}