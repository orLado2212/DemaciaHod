package frc.robot.hood;

import spikeslib.commandbased.motored.MotoredSubsystem;
import spikeslib.motors.TalonFXWrapper;
import spikeslib.motors.unified.SetpointType;
import spikeslib.motors.unified.UnifiedIdleMode;

public class Hood extends MotoredSubsystem {

    private final TalonFXWrapper motor;

    public Hood(String namespaceName, TalonFXWrapper motor) {
        super(namespaceName, motor);
        this.motor = motor;
        motor.setEncoderConversionFactor(HoodConstants.ENCODER_CONVERSION_FACTOR);
        motor.setIdleMode(UnifiedIdleMode.BRAKE);
        motor.setInverted(true);
    }

    public void setEncoderPosition(double newPosition) {
        motor.setEncoderPosition(newPosition);
    }

    @Override
    public boolean canMove() {
        return motor.get(SetpointType.CURRENT) < HoodConstants.MAX_CURRENT;
    }
}
