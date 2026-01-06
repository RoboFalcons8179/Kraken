// // Copyright (c) FIRST and other WPILib contributors.
// // Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MotorSubsystem;

public class Spin extends Command {

    private final DoubleSupplier velocity;
    private final MotorSubsystem motor;

    public Spin(MotorSubsystem subsystem, DoubleSupplier velocity) {
        this.motor = subsystem;
        this.velocity = velocity;
        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        motor.setVelocity(velocity.getAsDouble());
    }

    @Override
    public void end(boolean interrupted) {
        motor.setVelocity(velocity.getAsDouble());
    }

    @Override
    public boolean isFinished() {
        return false; // runs until button released
    }
}
