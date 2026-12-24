package frc.robot.hood;

import spikeslib.commandbased.motored.MotoredSubsystem;
import spikeslib.commandbased.motored.MoveMotoredSubsystemWithPID;
import spikeslib.control.*;
import spikeslib.dashboard.Namespace;
import spikeslib.dashboard.RootNamespace;
import spikeslib.motors.unified.SetpointType;

import java.util.function.Supplier;

public class SetHoodAngle extends MoveMotoredSubsystemWithPID {

    private static final Namespace namespace = new RootNamespace("set hood angle");
    private static final Supplier<ClosedLoopSettings> closedLoopSettings = namespace.addClosedLoopNamespace
            (HoodConstants.CLOSED_LOOP_SETTINGS);


    public SetHoodAngle(String commandName, MotoredSubsystem subsystem, Supplier<Double> angleDegrees) {
        super(commandName, subsystem, SetpointType.POSITION, angleDegrees, closedLoopSettings);
    }

    public static void updateNamespace() {
        namespace.update();
    }
}
