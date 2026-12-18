package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ArmConfig;
import frc.robot.Constants.ArmConstants;



public class ArmSubsystem extends SubsystemBase{
    private TalonFX armMotor = new TalonFX(ArmConstants.ARM_CONFIG.canID());
    private PositionVoltage controller = new PositionVoltage(0);

    public ArmSubsystem() {
        // armMotor cfig
        TalonFXConfiguration config = new TalonFXConfiguration();
            config.Slot0.kP = ArmConstants.ARM_PID.p();
            config.Slot0.kI = ArmConstants.ARM_PID.i();
            config.Slot0.kD = ArmConstants.ARM_PID.d();
            config.Slot0.kG = ArmConstants.ARM_PID.g();

            config.Feedback.SensorToMechanismRatio = ArmConstants.ARM_CONFIG.ratio();
            config.MotorOutput.Inverted = ArmConstants.ARM_CONFIG.invert() ? InvertedValue.Clockwise_Positive : InvertedValue.CounterClockwise_Positive;
            config.MotorOutput.NeutralMode = ArmConstants.ARM_CONFIG.neutralMode();

            config.CurrentLimits.StatorCurrentLimitEnable = ArmConstants.ARM_CONFIG.enableStatorLimit();
            config.CurrentLimits.SupplyCurrentLimitEnable = ArmConstants.ARM_CONFIG.enableSupplyLimit();
            config.CurrentLimits.StatorCurrentLimit = ArmConstants.ARM_CONFIG.statorLimit();
            config.CurrentLimits.SupplyCurrentLimit = ArmConstants.ARM_CONFIG.supplyLimit();

            armMotor.getConfigurator().apply(config);
    }

    private void internalSetPos(double rot) {
        armMotor.setControl(controller.withPosition(rot));
    }

    public Command setPosition(double rot) {
        return Commands.runOnce(() -> internalSetPos(rot), this);
    }


    @Override
    public void periodic() {
        // TODO Auto-generated method stub
        super.periodic();
    }
}
