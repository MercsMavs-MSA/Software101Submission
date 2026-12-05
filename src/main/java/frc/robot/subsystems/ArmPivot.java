package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ArmPivot extends SubsystemBase {


    // PLACEHOLDER VALUES

    private static final int MOTOR_ID = 1;

    // Gear ratio
    private static final double GEAR_RATIO = 1.0;

    // Sensor-to-mechanism ratio
    private static final double SENSOR_TO_MECHANISM_RATIO = 1.0;

    // Current limit in amps
    private static final double CURRENT_LIMIT = 20.0;

    // PID values
    private static final double kP = 0.0;
    private static final double kI = 0.0;
    private static final double kD = 0.0;

    // Starting position of the arm
    private static final double START_POSITION = 0.0;

    // Position to move toward when A is held
    private static final double UP_POSITION = 0.25;


    private final TalonFX armMotor = new TalonFX(MOTOR_ID);

    private final DutyCycleOut moveUpRequest =
        new DutyCycleOut(0.15);

    private final PositionVoltage positionRequest =
        new PositionVoltage(START_POSITION);

    public ArmPivot() {

        TalonFXConfiguration config =
            new TalonFXConfiguration();
     
        // Current Limit

        config.CurrentLimits.SupplyCurrentLimit =
            CURRENT_LIMIT;

        config.CurrentLimits.SupplyCurrentLimitEnable =
            true;

        // Sensor / Mechanism Ratio

        config.Feedback.SensorToMechanismRatio =
            SENSOR_TO_MECHANISM_RATIO;

        // PID

        config.Slot0.kP = kP;
        config.Slot0.kI = kI;
        config.Slot0.kD = kD;

        armMotor.getConfigurator().apply(config);

        armMotor.setPosition(START_POSITION);
    }


    public void moveUp() {

        armMotor.setControl(moveUpRequest);
    }

    /**
     * Returns the arm to its starting position.
     */
    public void returnToStart() {

        positionRequest.withPosition(START_POSITION);

        armMotor.setControl(positionRequest);
    }

    /**
     * Returns the current arm position.
     */
    public double getPosition() {

        return armMotor.getPosition().getValueAsDouble();
    }
}