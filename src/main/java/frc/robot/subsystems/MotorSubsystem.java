// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VelocityVoltage;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class MotorSubsystem extends SubsystemBase {

    private final TalonFX kraken = new TalonFX(14);
    private final TalonFXConfiguration krakenConfig = new TalonFXConfiguration();

    public MotorSubsystem() {
        krakenConfig.Slot0.kP = Constants.OperatorConstants.KPKraken;
        kraken.getConfigurator().apply(krakenConfig);
    }

    private final DutyCycleOut forwardReq = new DutyCycleOut(0.1);   // +50%
    private final DutyCycleOut reverseReq = new DutyCycleOut(-0.1);  // -50%
    private final DutyCycleOut stopReq    = new DutyCycleOut(0.0);
    private double pos = 10;

    private PositionVoltage positionVoltage = new PositionVoltage(0);
    private VelocityVoltage velocityVoltage = new VelocityVoltage(0);

    public void spinForward() {
        kraken.setControl(forwardReq);
        
    }

    public void spinReverse() {
        kraken.setControl(reverseReq);
        
    }

    public void setKrakenPosition(){
        kraken.setControl(positionVoltage.withPosition(pos));
    }
    
    public void stop() {
        kraken.setControl(stopReq);
        System.out.println("STOP!");
    }

    public double getPose() {
        return kraken.getPosition().getValueAsDouble();
    }

    public void setVelocity(double v) {
        kraken.setControl(velocityVoltage.withVelocity(v));
    }
}
