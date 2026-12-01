package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.LED;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class FlywheelSubsystem extends SubsystemBase {

    private final DcMotorEx motor;
    private final Telemetry telemetry;
    private final LED greenLed;
    private final LED redLed;
    private final CRServo gate;

    public static final double GATE_OPEN_POWER = 1.0;
    public static final double GATE_CLOSE_POWER = -1.0;
    public static final double GATE_STOP_POWER = 0.0;
    private static final int MAX_VELOCITY = 1300;

    private static final int GATE_OPEN_DURATION = 225;
    private static final int GATE_CLOSE_DURATION = 237;

    public FlywheelSubsystem(HardwareMap hardwareMap, String motorName, Telemetry telemetry) {
        this.telemetry = telemetry;
        this.greenLed = hardwareMap.get(LED.class, "greenLed");
        this.redLed = hardwareMap.get(LED.class, "redLed");
        this.gate = hardwareMap.get(CRServo.class, "gate");

        motor = hardwareMap.get(DcMotorEx.class, motorName);
        motor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setVelocityPIDFCoefficients(300, 0, 0, 0); // only change 1st value

        // Initialize gate continuous servo to stop / closed position
        stopGate();

        telemetry.addData("MAX VELOCITY:", MAX_VELOCITY);
        telemetry.update();
        redLed.off();
        greenLed.off();
    }

    /**
     * Spins the gate continuous servo forward (open).
     */
    public void openGate() {
        toggleGate(true);
    }

    /**
     * Spins the gate continuous servo in reverse (close).
     */
    public void closeGate() {
        toggleGate(false);
    }

    /**
     * Stops the gate continuous servo.
     */
    public void stopGate() {
        gate.setPower(GATE_STOP_POWER);
    }

    /**
     * Rotates the continuous rotation gate servo 180 degrees anticlockwise for a specified duration in milliseconds.
     */
    public void toggleGate(boolean open) {
        new Thread(() -> {
            try {
                int gateDuration = 0;
                if(open) {
                    gateDuration = GATE_OPEN_DURATION;
                    gate.setPower(GATE_OPEN_POWER);
                } else {
                    gateDuration = GATE_CLOSE_DURATION;
                    gate.setPower(GATE_CLOSE_POWER);
                }
                Thread.sleep(gateDuration);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                stopGate();
            }
        }).start();
    }

    public void setGatePower(double power) {
        gate.setPower(power);
    }

    public double getGatePower() {
        return gate.getPower();
    }

    // Backwards compatibility aliases if any code calls setGatePosition / getGatePosition
    public void setGatePosition(double position) {
        setGatePower(position);
    }

    public double getGatePosition() {
        return getGatePower();
    }

    public void setGateDirection(CRServo.Direction direction) {
        gate.setDirection(direction);
    }

    public void launch() {
        motor.setVelocity(MAX_VELOCITY);
    }

    public void stop() {
        motor.setPower(0);
        stopGate();
        greenLed.off();
    }

    @Override
    public void periodic() {
        telemetry.addData("Current Velocity", motor.getVelocity());
        telemetry.addData("Gate Power", gate.getPower());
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
