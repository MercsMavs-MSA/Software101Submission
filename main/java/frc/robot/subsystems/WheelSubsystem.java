package frc.robot.subsystems;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;


public class WheelSubsystem extends SubsystemBase {
     private final TalonFX wheelMotor =
      new TalonFX(43);
  private final VelocityVoltage request =
      new VelocityVoltage(0);
 
  public WheelSubsystem() {
    TalonFXConfiguration cfg = new TalonFXConfiguration();
    cfg.Slot0.kP = 0;  
    cfg.Slot0.kS = 0;
    cfg.Slot0.kV = 0;  

     cfg.CurrentLimits.StatorCurrentLimitEnable = true;
     cfg.CurrentLimits.SupplyCurrentLimitEnable = true;
     cfg.CurrentLimits.StatorCurrentLimit = 80;
     cfg.CurrentLimits.SupplyCurrentLimit = 60;
     cfg.Feedback.SensorToMechanismRatio =    Constants.SPINDEXER_GEAR_RATIO;

    wheelMotor.getConfigurator().apply(cfg);
  }
 
  public void goToVelocity(double rotations) {
    wheelMotor.setControl(
        request.withVelocity(rotations));
  }

    
}
