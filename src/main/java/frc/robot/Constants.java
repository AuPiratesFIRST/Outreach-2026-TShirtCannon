// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/** Hardware ids and drive tunables for the outreach t-shirt cannon. */
public final class Constants {
  private Constants() {}

  public static final class Drive {
    public static final int kFrontLeftCanId = 3;
    public static final int kBackLeftCanId = 12;
    public static final int kFrontRightCanId = 1;
    public static final int kBackRightCanId = 4;

    /**
     * Gearboxes on a side face the same way, so only the right leader is inverted. Positive
     * output is then forward on both sides. Flip a side here if the robot spins or a pair of
     * motors fights itself.
     */
    public static final boolean kInvertLeft = false;

    public static final boolean kInvertRight = true;
    public static final boolean kInvertBackLeft = false;
    public static final boolean kInvertBackRight = false;

    /** Fuse on each SparkMax power channel, amps. */
    public static final int kFuseAmps = 30;

    /**
     * Per-motor current limit, amps. Each SparkMax has its own. Kept at the fuse so a stall folds
     * the controller back before the fuse opens.
     */
    public static final int kCurrentLimitAmps = 30;

    /** Bus voltage the leaders compensate to, so sag does not change the stick feel. */
    public static final double kNominalVoltage = 12.0;

    /** Seconds for a leader to ramp from stopped to full stick. Followers copy that output. */
    public static final double kOpenLoopRampSeconds = 0.1;

    /** Stick travel inside this band is stopped, then the rest of the throw is rescaled. */
    public static final double kDeadband = 0.05;

    /** Speed cap on enable, percent of full output. Left stick click cannot go under this. */
    public static final int kMinOutputPercent = 30;

    /** Right stick click cannot take the cap over this. */
    public static final int kMaxOutputPercent = 100;

    /** One stick click moves the cap by this many percent of full output. */
    public static final int kOutputStepPercent = 10;

    /** Squares the sticks so small movements are finer. Sign is preserved. */
    public static final boolean kSquareInputs = true;

    private Drive() {}
  }

  public static final class OperatorInterface {
    /** First gamepad the Driver Station lists. Left stick is the left side, right stick the right. */
    public static final int kDriverControllerPort = 0;

    private OperatorInterface() {}
  }
}
