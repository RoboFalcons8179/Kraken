 package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import frc.robot.subsystems.MotorSubsystem;

public class SetPosition extends InstantCommand {

    private final MotorSubsystem subsystem;
    private final DoubleSupplier pos;

    public SetPosition(MotorSubsystem subsystem, DoubleSupplier pos) {
        this.subsystem = subsystem;
        this.pos = pos;
        addRequirements(subsystem);
    }

    
    @Override
    public void initialize() {
        subsystem.setPos(pos.getAsDouble());
    }
}


