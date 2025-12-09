package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MotorSubsystem;

public class SetKrakenPosition extends Command {

    private final MotorSubsystem subsystem;

    public SetKrakenPosition(MotorSubsystem subsystem) {
        this.subsystem = subsystem;
        addRequirements(subsystem);
    }

    
    @Override
    public void initialize() {
        subsystem.setKrakenPosition();
    }

    @Override
    public void end(boolean interrupted) {
        subsystem.stop();
    }

    @Override
    public boolean isFinished() {
        return false; // runs until button released
    }
}