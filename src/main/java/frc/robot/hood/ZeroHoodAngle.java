package frc.robot.hood;

import spikeslib.commandbased.motored.MoveMotoredSubsystem;

public class ZeroHoodAngle extends MoveMotoredSubsystem {

    private final Hood hood;

    public ZeroHoodAngle(String commandName, Hood hood) {
        super(commandName, hood, () -> HoodConstants.ZEROING_SPEED);
        this.hood = hood;
    }

    @Override
    public void end(boolean interrupted) {
        super.end(interrupted);
        hood.setEncoderPosition(HoodConstants.BOTTOM_ENCODER_POSITION);
    }
}
