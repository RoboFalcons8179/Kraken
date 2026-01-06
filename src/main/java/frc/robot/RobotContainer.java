// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.subsystems.MotorSubsystem;
import frc.robot.commands.ControlMotor;
import frc.robot.commands.SetPosition;
import frc.robot.commands.Spin;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;

public class RobotContainer {

    private final MotorSubsystem motorSubsystem = new MotorSubsystem();
    private final XboxController controller = new XboxController(0);

    public RobotContainer() {
        configureBindings();

        motorSubsystem.setDefaultCommand(new ControlMotor(motorSubsystem));
    }

    public void periodic() {
        double motorPOVPose = motorSubsystem.getPose();
        SmartDashboard.putNumber("Motor POV Pose", motorPOVPose);
        SmartDashboard.putNumber("Motor Velocity (rot s)", motorSubsystem.getKrakenVelocity());
        SmartDashboard.putNumber("Arm Position", motorSubsystem.getDummyPos());
        SmartDashboard.putNumber("Arm Velocity (rot s)", motorSubsystem.getDummyVelocity());
    }

    private void configureBindings() {

        // Button A -> spin forward while held
        new JoystickButton(controller, XboxController.Button.kA.value)
            .onTrue(new Spin(motorSubsystem, () -> 0.5)).onFalse(new Spin(motorSubsystem, () -> 0));

        // Button B -> spin reverse while held
        new JoystickButton(controller, XboxController.Button.kB.value)
            .onTrue(new Spin(motorSubsystem, () -> -0.5)).onFalse(new Spin(motorSubsystem, () -> 0));

         new JoystickButton(controller, XboxController.Button.kY.value)
             .onTrue(new SetPosition(motorSubsystem, () -> 0.5));
    }
}


 

