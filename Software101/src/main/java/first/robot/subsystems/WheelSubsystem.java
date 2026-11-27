package first.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.CANBus;
import first.robot.Constants;

public class WheelSubsystem extends org.wpilib.command2.SubsystemBase {

  private final TalonFX wheelMotor = new TalonFX(43, new CANBus("rio"));
  private final VelocityVoltage request = new VelocityVoltage(0);
 
  public WheelSubsystem() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.Slot0.kP = 0; 
    config.Slot0.kS = 0;
    config.Slot0.kV = 0;
    config.Slot0.kA = 0;

    config.CurrentLimits.StatorCurrentLimitEnable = true;
    config.CurrentLimits.SupplyCurrentLimitEnable = true;
    config.CurrentLimits.StatorCurrentLimit = 80;
    config.CurrentLimits.SupplyCurrentLimit = 60;
    config.Feedback.SensorToMechanismRatio =    Constants.SPINDEXER_GEAR_RATIO;

    wheelMotor.getConfigurator().apply(config);
  }
 
  public void goToVelocity(double velocity) {
    wheelMotor.setControl(
        request.withVelocity(velocity));
  }
}

