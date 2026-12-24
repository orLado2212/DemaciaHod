package frc.robot.hood;

import com.ctre.phoenix6.CANBus;
import spikeslib.control.*;

public interface HoodConstants {
    double GEAR_RATIO = 1;
    double ENCODER_CONVERSION_FACTOR = GEAR_RATIO * 360;
    double MAX_CURRENT = -1;
    double BOTTOM_ENCODER_POSITION = 0;
    double ZEROING_SPEED = 0;
    int MOTOR_ID = -1;
    CANBus MOTOR_CANBUS = new CANBus();
    String NAMESPACE_NAME = "HOOD";
    boolean INVERTED = false;
    ClosedLoopSettings CLOSED_LOOP_SETTINGS = new ClosedLoopSettings(
                    new PIDSettings(0, 0),
                    new FFSettings(0, 0, 0, FFController.ControlMode.LINEAR_POSITION),
                    new SetpointSettings(0, 0));
    boolean UPDATE_PID_PERIODICALLY = true;
}
