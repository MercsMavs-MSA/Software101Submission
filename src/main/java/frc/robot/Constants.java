// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix6.signals.NeutralModeValue;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public record ArmPID(double p, double i, double d, double g) {}
  public record ArmConfig(
    int canID,
    boolean enableStatorLimit,
    boolean enableSupplyLimit,
    double statorLimit,
    double supplyLimit,
    double ratio,
    boolean invert,
    NeutralModeValue neutralMode
    ) {}

  public static class ArmConstants {
      public static final ArmPID ARM_PID = new ArmPID(0.8,0,0.04,0.75); // idk what values to put so i took them from the sim website thingy

      public static final ArmConfig ARM_CONFIG = new ArmConfig(3, true, false, 80d, 60d, 110, false, NeutralModeValue.Brake);
  }
}
