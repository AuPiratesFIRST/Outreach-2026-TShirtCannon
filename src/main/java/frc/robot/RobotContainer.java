// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.DriveSubsystem;

public class RobotContainer {
  private final DriveSubsystem m_drive = new DriveSubsystem();

  private final CommandXboxController m_driver =
      new CommandXboxController(Constants.OperatorInterface.kDriverControllerPort);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    // Xbox stick Y is negative when pushed forward. The drive wants forward positive.
    m_drive.setDefaultCommand(
        m_drive
            .run(() -> m_drive.tankDrive(-m_driver.getLeftY(), -m_driver.getRightY()))
            .withName("TankDrive"));

    // One click, one step. These do not require the drive, so tank drive keeps feeding
    // the motors on the cycle the cap changes.
    m_driver.leftStick().onTrue(Commands.runOnce(m_drive::shiftDown).withName("ShiftDown"));
    m_driver.rightStick().onTrue(Commands.runOnce(m_drive::shiftUp).withName("ShiftUp"));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
