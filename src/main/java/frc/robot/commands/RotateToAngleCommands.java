package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.RTAConstants;
import frc.robot.subsystems.DriveBaseSubsystem;

// new command: rotateToAngle you rotate to a specific angle (45 degrees)
// it uses a PID
// it should be considered finished once you are within some angle
public class RotateToAngleCommands extends Command {
  private DriveBaseSubsystem m_drive;
  private double m_targetAngleDegrees;
  private PIDController m_pid;

  private static final double kP = RTAConstants.kp2;
  private static final double kI = RTAConstants.ki2;
  private static final double kD = RTAConstants.kd2;
  private static final double kAngleToleranceDeg = RTAConstants.kAngleToleranceDeg;
  private static final double kMaxOutput = RTAConstants.kMaxOutput;

  public RotateToAngleCommands(DriveBaseSubsystem drive, double targetAngleDegrees) {
    m_drive = drive;
    m_targetAngleDegrees = targetAngleDegrees;

    m_pid = new PIDController(kP, kI, kD);

    // Gyro wraps around at -180 and 180 degrees
    m_pid.enableContinuousInput(-180.0, 180.0);

    // Define acceptable error range for considers 'finished'
    m_pid.setTolerance(kAngleToleranceDeg);

    // Require the drive base subsystem (Works now because class extends Command!)
    addRequirements(m_drive);
  }

  public void initialize() {
    m_pid.reset();
  }

  public void execute() {
    double currentHeading = m_drive.getHeading().getDegrees();
    double output = m_pid.calculate(currentHeading, m_targetAngleDegrees);

    output = MathUtil.clamp(output, -kMaxOutput, kMaxOutput);
    m_drive.arcade(0, output);
  }

  @Override
  public void end(boolean interrupted) {
    m_drive.stop();
  }

  @Override
  public boolean isFinished() {
    return m_pid.atSetpoint();
  }
}
