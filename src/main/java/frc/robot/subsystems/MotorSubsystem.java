package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionVoltage;

import com.ctre.phoenix.motorcontrol.FeedbackDevice;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class MotorSubsystem extends SubsystemBase {

    private final TalonFX kraken = new TalonFX(Constants.MotorConstants.driverID);
    private final TalonSRX armEncoderDummy = new TalonSRX(Constants.MotorConstants.armEncoderDummyID);
    private final PIDController velPID = new PIDController(Constants.MotorConstants.KPKraken, Constants.MotorConstants.KIKraken, 0);
    private final PIDController posPID = new PIDController(Constants.MotorConstants.KPKraken, Constants.MotorConstants.KIKraken, 0);
    
    private final PositionVoltage positionVoltage = new PositionVoltage(0);

    private double velocity = 0;
    private double pos = 1;



    public MotorSubsystem() {

        TalonFXConfiguration krakenConfig = new TalonFXConfiguration();
        krakenConfig.Slot0.kP = Constants.MotorConstants.KPKraken;
        kraken.getConfigurator().apply(krakenConfig);

        TalonSRXConfiguration srxCfg = new TalonSRXConfiguration();
        srxCfg.primaryPID.selectedFeedbackSensor = FeedbackDevice.QuadEncoder;
        armEncoderDummy.configAllSettings(srxCfg);

        kraken.setPosition(0);
        armEncoderDummy.setSelectedSensorPosition(0);

    }

    public void setKrakenPosition(double pos){
        kraken.setControl(positionVoltage.withPosition(pos));
    }

    public double getPose() {
        return kraken.getPosition().getValueAsDouble();
    }

    public double getDummyPos() {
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
        System.out.println(velocity);
        this.velocity = velocity;
    }

    public void setPos(double pos) {
        this.pos = pos;
    }

    private void runVelocity(double velocity) {
        System.out.println("vel");
         double measured = getDummyVelocity();

        double power = velPID.calculate(measured, velocity);

        kraken.setControl(new DutyCycleOut(velocity != 0 ? power : 0));
    }

     public void controlMotors() {
         System.out.println(velocity);
         System.out.println("DEFAULT");

         if (velocity != 0) {
             runVelocity(velocity);
         } else {
             runPos(pos);
         }

     }
    

    private void runPos(double pos) {
        System.out.println("pos");

        double measured = getDummyPos();

        double power = posPID.calculate(measured, pos);

        kraken.setControl(new DutyCycleOut(power));
    }

    
}


