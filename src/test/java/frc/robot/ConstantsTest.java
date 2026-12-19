// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class ConstantsTest {
  @Test
  void driveCanIdsAreUnique() {
    var ids =
        List.of(
            Constants.Drive.kFrontLeftCanId,
            Constants.Drive.kBackLeftCanId,
            Constants.Drive.kFrontRightCanId,
            Constants.Drive.kBackRightCanId);

    assertEquals(ids.size(), new HashSet<>(ids).size());
  }

  @Test
  void currentLimitStaysAtOrUnderTheFuse() {
    assertTrue(Constants.Drive.kCurrentLimitAmps <= Constants.Drive.kFuseAmps);
  }

  @Test
  void driveSpeedBandIsThirtyToFullInTenPercentSteps() {
    assertEquals(30, Constants.Drive.kMinOutputPercent);
    assertEquals(100, Constants.Drive.kMaxOutputPercent);
    assertEquals(10, Constants.Drive.kOutputStepPercent);
  }
}
