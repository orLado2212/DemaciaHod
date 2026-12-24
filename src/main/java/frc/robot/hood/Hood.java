package frc.robot.hood;

import spikeslib.commandbased.motored.MotoredSubsystem;
import spikeslib.motors.TalonFXWrapper;
import spikeslib.motors.unified.SetpointType;
import spikeslib.motors.unified.UnifiedIdleMode;

public class Hood extends MotoredSubsystem {

    private final TalonFXWrapper motor;

    private static Hood instance;

    public static Hood getInstance() {
        if (instance == null) {
            instance = new Hood(
                    HoodConstants.NAMESPACE_NAME,
                    new TalonFXWrapper(HoodConstants.MOTOR_ID, HoodConstants.MOTOR_CANBUS)
            );
        }
        return instance;
    }

    private Hood(String namespaceName, TalonFXWrapper motor) {
        super(namespaceName, motor);
        this.motor = motor;
        configureMotor();
        configureDashboard();
    }

    public void configureMotor() {
        motor.setEncoderConversionFactor(HoodConstants.ENCODER_CONVERSION_FACTOR);
        motor.setIdleMode(UnifiedIdleMode.BRAKE);
        motor.setInverted(HoodConstants.INVERTED);
    }

    public void setEncoderPosition(double newPosition) {
        motor.setEncoderPosition(newPosition);
    }

    @Override
    public boolean canMove() {
        return motor.get(SetpointType.CURRENT) < HoodConstants.MAX_CURRENT;
    }

    @Override
    public void periodic() {
        super.periodic();
        if (HoodConstants.UPDATE_PID_PERIODICALLY) {
            SetHoodAngle.updateNamespace();
        }
    }

    public void configureDashboard() {
        namespace.publishDouble("velocity", () -> motor.get(SetpointType.VELOCITY));
    }
}
