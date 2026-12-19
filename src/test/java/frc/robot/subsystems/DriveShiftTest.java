// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import static org.junit.jupiter.api.Assertions.assertEquals;

import frc.robot.Constants;
import org.junit.jupiter.api.Test;

class DriveShiftTest {
  @Test
  void startsAtThirtyAndClimbsToFullInTenPercentSteps() {
    int percent = Constants.Drive.kMinOutputPercent;

    assertEquals(30, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
    assertEquals(40, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, Constants.Drive.kOutputStepPercent);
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
  void downShiftStopsAtThirty() {
    int percent = Constants.Drive.kMaxOutputPercent;

    percent = DriveSubsystem.nextOutputPercent(percent, -Constants.Drive.kOutputStepPercent);
    assertEquals(90, percent);
    percent = 30;
    percent = DriveSubsystem.nextOutputPercent(percent, -Constants.Drive.kOutputStepPercent);
    assertEquals(30, percent);
    percent = DriveSubsystem.nextOutputPercent(percent, -1000);
    assertEquals(30, percent);
  }

  @Test
  void upShiftStopsAtFull() {
    assertEquals(100, DriveSubsystem.nextOutputPercent(100, 10));
    assertEquals(100, DriveSubsystem.nextOutputPercent(30, 1000));
  }

  @Test
  void oneDownFromFortyLandsOnTheFloor() {
    assertEquals(30, DriveSubsystem.nextOutputPercent(40, -Constants.Drive.kOutputStepPercent));
    assertEquals(40, DriveSubsystem.nextOutputPercent(30, Constants.Drive.kOutputStepPercent));
  }

  @Test
  void offGridValuesStillClampToTheBand() {
    assertEquals(30, DriveSubsystem.nextOutputPercent(31, -Constants.Drive.kOutputStepPercent));
    assertEquals(100, DriveSubsystem.nextOutputPercent(99, Constants.Drive.kOutputStepPercent));
    assertEquals(30, DriveSubsystem.nextOutputPercent(0, 0));
    assertEquals(100, DriveSubsystem.nextOutputPercent(140, 0));
  }
}
