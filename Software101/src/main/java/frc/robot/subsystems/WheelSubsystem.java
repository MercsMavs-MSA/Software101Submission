package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class WheelSubsystem extends SubsystemBase {
    private final TalonFX wheelMotor = new TalonFX(43);
    private final VelocityVoltage request = new VelocityVoltage(0);
    public WheelSubsystem()
    {
        TalonFXConfiguration cfg = new TalonFXConfiguration();
        cfg.Slot0.kP = 0;
        cfg.Slot0.kV = 0;
        cfg.Slot0.kD = 0;
        config.CurrentLimits.StatorCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimitEnable = true;
        config.CurrentLimits.StatorCurrentLimit = 80;
        config.CurrentLimits.SupplyCurrentLimit = 60;
        config.Feedback.SensorToMechanismRatio = Constants.SPINDEXER_GEAR_RATIO;
        wheelMotor.getConfigurator().apply(cfg);

    }
    public void goToVelocity(double rotation)

    {
        wheelMotor.setControl(
            request.withVelocity(rotations));
        }
    }

