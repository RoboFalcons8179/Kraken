package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VelocityVoltage;

import com.ctre.phoenix.motorcontrol.FeedbackDevice;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class MotorSubsystem extends SubsystemBase {

    private final TalonFX kraken = new TalonFX(Constants.MotorConstants.driverID);
    private final TalonSRX armEncoderDummy = new TalonSRX(Constants.MotorConstants.armEncoderDummyID);

    private final PositionVoltage positionVoltage = new PositionVoltage(0);
    private final VelocityVoltage velocityVoltage = new VelocityVoltage(0);


    public MotorSubsystem() {

        TalonFXConfiguration krakenConfig = new TalonFXConfiguration();
        krakenConfig.Slot0.kP = Constants.MotorConstants.KPKraken;
        kraken.getConfigurator().apply(krakenConfig);

        TalonSRXConfiguration srxCfg = new TalonSRXConfiguration();
        srxCfg.primaryPID.selectedFeedbackSensor = FeedbackDevice.QuadEncoder;
        armEncoderDummy.configAllSettings(srxCfg);
    }

    public void setKrakenPosition(double pos){
        kraken.setControl(positionVoltage.withPosition(pos));
    }

    public double getPose() {
        return kraken.getPosition().getValueAsDouble();
    }

    public double getArmPos() {
        return armEncoderDummy.getSelectedSensorPosition() / Constants.MotorConstants.SRX_CPR;
    }

    public double getKrakenVelocity() {
        return kraken.getVelocity().getValueAsDouble();
    }

    public double getDummyVelocity() {
        double countsPer100ms = armEncoderDummy.getSelectedSensorVelocity();
        return (countsPer100ms * 10.0) / Constants.MotorConstants.SRX_CPR;
    }

    public void setVelocity(double velocity) {

        var pid = new PIDController(Constants.MotorConstants.KPKraken, Constants.MotorConstants.KIKraken, 0);

        double measured = getDummyVelocity();

        double power = pid.calculate(measured, velocity);

        kraken.setControl(new DutyCycleOut(velocity != 0 ? power : 0));

        pid.close();
    }
}
