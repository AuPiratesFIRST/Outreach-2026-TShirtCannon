// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import static org.junit.jupiter.api.Assertions.assertEquals;

import frc.robot.Constants;
import org.junit.jupiter.api.Test;

class DriveShiftTest {
  @Test
  void startsAtHalfAndClimbsToFullInTenPercentSteps() {
    int percent = Constants.Drive.kMinOutputPercent;

    assertEquals(50, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
    assertEquals(60, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
    assertEquals(70, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
    assertEquals(80, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
    assertEquals(90, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
    assertEquals(100, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
    assertEquals(100, percent);
  }

  @Test
  void downShiftStopsAtHalf() {
    int percent = Constants.Drive.kMaxOutputPercent;

    percent = DriveSubsystem.nextOutputPercent(percent, -Constants.Drive.kOutputStepPercent);
    assertEquals(90, percent);
    percent = 50;
    percent = DriveSubsystem.nextOutputPercent(percent, -Constants.Drive.kOutputStepPercent);
    assertEquals(50, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, -1000);
    assertEquals(50, percent);
  }

  @Test
  void upShiftStopsAtFull() {
    assertEquals(100, DriveSubsystem.nextOutputPercent(100, 10));
    assertEquals(100, DriveSubsystem.nextOutputPercent(50, 1000));
  }
}
