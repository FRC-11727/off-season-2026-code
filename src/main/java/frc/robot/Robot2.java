package frc.robot;

import org.littletonrobotics.junction.LogFileUtil;
import org.littletonrobotics.junction.LoggedRobot;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.networktables.NT4Publisher;
import org.littletonrobotics.junction.wpilog.WPILOGReader;
import org.littletonrobotics.junction.wpilog.WPILOGWriter;

public class Robot2 extends LoggedRobot {
  private RobotContainer m_robotContainer;

  public Robot2() {
    // Record project metadata
    Logger.recordMetadata("ProjectName", "MyRobot");

    if (isReal()) {
      // Write logs to USB flash drive on roboRIO and publish to NetworkTables
      Logger.addDataReceiver(new WPILOGWriter());
      Logger.addDataReceiver(new NT4Publisher());
    } else {
      // Setup replay mode for simulation (optional/customizable)
      setUseTiming(false);
      String logPath = LogFileUtil.findReplayLog();
      Logger.setReplaySource(new WPILOGReader(logPath));
      Logger.addDataReceiver(new WPILOGWriter(LogFileUtil.addPathSuffix(logPath, "_sim")));
    }

    // Start AdvantageKit logger
    Logger.start();

    // Instantiate RobotContainer after starting the logger
    m_robotContainer = new RobotContainer();
  }

  // ... rest of Robot.java ...
}
