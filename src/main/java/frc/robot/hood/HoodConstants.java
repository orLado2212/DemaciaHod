package frc.robot.hood;

public interface HoodConstants {
    double GEAR_RATIO = 1;
    double ENCODER_CONVERSION_FACTOR = GEAR_RATIO * 360;
    double MAX_CURRENT = -1;
    double BOTTOM_ENCODER_POSITION = 0;
    double ZEROING_SPEED = 0;
    int MOTOR_ID = -1;
    int MOTOR_CANBUS = -1;
    String NAMESPACE_NAME  = "HOOD";
    Boolean FALSE = false;
}
