// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.REVLibError;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

/**
 * Four-NEO tank drive. The front SparkMax on each side is the leader. The back SparkMax follows
 * it, so each stick is one voltage for that side.
 */
public class DriveSubsystem extends SubsystemBase {
  private final SparkMax m_frontLeft =
      new SparkMax(Constants.Drive.kFrontLeftCanId, MotorType.kBrushless);
  private final SparkMax m_backLeft =
      new SparkMax(Constants.Drive.kBackLeftCanId, MotorType.kBrushless);
  private final SparkMax m_frontRight =
      new SparkMax(Constants.Drive.kFrontRightCanId, MotorType.kBrushless);
  private final SparkMax m_backRight =
      new SparkMax(Constants.Drive.kBackRightCanId, MotorType.kBrushless);

  private final DifferentialDrive m_differentialDrive;

  private int m_outputPercent = Constants.Drive.kMinOutputPercent;

  public DriveSubsystem() {
    SparkMaxConfig limits = new SparkMaxConfig();
    limits.idleMode(IdleMode.kBrake).smartCurrentLimit(Constants.Drive.kCurrentLimitAmps);

    // Ramp and voltage compensation stay on the leaders. Follow mode copies the leader duty
    // cycle, so the same shaping on a follower would scale that output a second time.
    SparkMaxConfig leftLeader = new SparkMaxConfig();
    leftLeader
        .apply(limits)
        .inverted(Constants.Drive.kInvertLeft)
        .voltageCompensation(Constants.Drive.kNominalVoltage)
        .openLoopRampRate(Constants.Drive.kOpenLoopRampSeconds);

    SparkMaxConfig rightLeader = new SparkMaxConfig();
    rightLeader
        .apply(limits)
        .inverted(Constants.Drive.kInvertRight)
        .voltageCompensation(Constants.Drive.kNominalVoltage)
        .openLoopRampRate(Constants.Drive.kOpenLoopRampSeconds);

    SparkMaxConfig backLeft = new SparkMaxConfig();
    backLeft.apply(limits).follow(m_frontLeft, Constants.Drive.kInvertBackLeft);

    SparkMaxConfig backRight = new SparkMaxConfig();
    backRight.apply(limits).follow(m_frontRight, Constants.Drive.kInvertBackRight);

    configure(m_frontLeft, leftLeader);
    configure(m_frontRight, rightLeader);
    configure(m_backLeft, backLeft);
    configure(m_backRight, backRight);

    m_differentialDrive = new DifferentialDrive(m_frontLeft::set, m_frontRight::set);
    m_differentialDrive.setDeadband(Constants.Drive.kDeadband);
    applyOutputLimit();
  }

  /** One click of the right stick. Stops at full output. */
  public void shiftUp() {
    m_outputPercent = nextOutputPercent(m_outputPercent, Constants.Drive.kOutputStepPercent);
    applyOutputLimit();
  }

  /** One click of the left stick. Stops at the minimum output. */
  public void shiftDown() {
    m_outputPercent = nextOutputPercent(m_outputPercent, -Constants.Drive.kOutputStepPercent);
    applyOutputLimit();
  }

  /**
   * Next speed cap, in percent. The result stays inside the min-to-max band.
   *
   * @param currentPercent current cap
   * @param deltaPercent signed step, percent of full output
   * @return capped percent
   */
  static int nextOutputPercent(int currentPercent, int deltaPercent) {
    int next = currentPercent + deltaPercent;
    if (next < Constants.Drive.kMinOutputPercent) {
      return Constants.Drive.kMinOutputPercent;
    }
    if (next > Constants.Drive.kMaxOutputPercent) {
      return Constants.Drive.kMaxOutputPercent;
    }
    return next;
  }

  /**
   * Tank drive. Forward on the robot is positive.
   *
   * @param leftSpeed left side, [-1, 1]
   * @param rightSpeed right side, [-1, 1]
   */
  public void tankDrive(double leftSpeed, double rightSpeed) {
    m_differentialDrive.tankDrive(leftSpeed, rightSpeed, Constants.Drive.kSquareInputs);
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("Drive/Left command", m_frontLeft.get());
    SmartDashboard.putNumber("Drive/Right command", m_frontRight.get());
    SmartDashboard.putNumber("Drive/Speed limit percent", m_outputPercent);
  }

  private void applyOutputLimit() {
    m_differentialDrive.setMaxOutput(m_outputPercent / 100.0);
  }

  private static void configure(SparkMax motor, SparkMaxConfig config) {
    REVLibError error =
        motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    if (error != REVLibError.kOk) {
      DriverStation.reportError(
          "SparkMax " + motor.getDeviceId() + " failed to configure: " + error, false);
    }
  }
}
