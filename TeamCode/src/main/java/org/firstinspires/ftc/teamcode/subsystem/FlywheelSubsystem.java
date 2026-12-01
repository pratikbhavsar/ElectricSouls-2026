package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.LED;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class FlywheelSubsystem extends SubsystemBase {

    private final DcMotorEx motor;
    private final Telemetry telemetry;
    private final LED greenLed;
    private final LED redLed;
    private final Servo gate;

    public static final double GATE_OPEN_POSITION = 1.0;  // 180 degrees
    public static final double GATE_CLOSED_POSITION = 0.0; // 0 degrees
    private static final int MAX_VELOCITY = 1300;

    public FlywheelSubsystem(HardwareMap hardwareMap, String motorName, Telemetry telemetry) {
        this.telemetry = telemetry;
        this.greenLed = hardwareMap.get(LED.class, "greenLed");
        this.redLed = hardwareMap.get(LED.class, "redLed");
        this.gate = hardwareMap.get(Servo.class, "gate");

        motor = hardwareMap.get(DcMotorEx.class, motorName);
        motor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setVelocityPIDFCoefficients(300, 0, 0, 0); // only change 1st value

        // Initialize gate servo to closed position (0 degrees)
        closeGate();

        telemetry.addData("MAX VELOCITY:", MAX_VELOCITY);
        telemetry.update();
        redLed.off();
        greenLed.off();
    }

    /**
     * Rotates the gate servo 180 degrees counter-clockwise (anticlockwise).
     */
    public void rotate180Anticlockwise() {
        gate.setPosition(1.0); // 1.0 corresponds to 180 degrees
    }

    /**
     * Rotates the gate servo back to 0 degrees.
     */
    public void rotate0Degrees() {
        gate.setPosition(0.0);
    }

    public void openGate() {
        rotate180Anticlockwise();
    }

    public void closeGate() {
        rotate0Degrees();
    }

    public void setGatePosition(double position) {
        gate.setPosition(position);
    }

    public double getGatePosition() {
        return gate.getPosition();
    }

    public void setGateDirection(Servo.Direction direction) {
        gate.setDirection(direction);
    }

    public void launch() {
        motor.setVelocity(MAX_VELOCITY);
    }

    public void stop() {
        motor.setPower(0);
        closeGate();
        greenLed.off();
    }

    @Override
    public void periodic() {
        telemetry.addData("Current Velocity", motor.getVelocity());
        telemetry.addData("Gate Position", gate.getPosition());
        telemetry.update();
        setgreenLed();
    }

    public void setgreenLed() {
        if (motor.getVelocity() >= 1200) {
            greenLed.on();
        } else {
            greenLed.off();
        }
    }
}
