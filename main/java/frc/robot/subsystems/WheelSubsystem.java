package frc.robot.subsystems;

import java.io.ObjectInputFilter.Config;

import edu.wpi.first.wpilibj.PowerDistribution;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class WheelSubsystem extends SubsystemBase{
    private final TalonFX wheelMotor =
        new TalonFX(43);
    private final VelocityVoltage request =
        new VelocityVoltage(0);
    
        public WheelSubsystem() {
            TalonFXConfiguration cfg = new TalonFXConfiguration();

            cfg.CurrentLimits.StatorCurrentLimitEnable = true;
            cfg.CurrentLimits.SupplyCurrentLimitEnable = true;
            
            cfg.CurrentLimits.StatorCurrentLimit = 80;
            cfg.CurrentLimits.SupplyCurrentLimit = 60;
            cfg.Feedback.SensorToMechanismRatio = Constants.SPINDEXER_GEAR_RATIO;
            cfg.Slot0.kS = 0;
            cfg.Slot0.kV = 0;
            cfg.Slot0.kA = 0;
            cfg.Slot0.kP = 0;
            wheelMotor.getConfigurator().apply(cfg);
            
        }

        public void goToVelocity(double rotations) {
            wheelMotor.setControl(
                request.withVelocity(rotations));
        }
    
}
