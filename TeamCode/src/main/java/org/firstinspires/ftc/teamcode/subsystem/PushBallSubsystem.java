package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class PushBallSubsystem extends SubsystemBase {
    private final MotorEx launcherMotor;
    private final DcMotorEx pushBall;
    private final Telemetry telemetry;

    // Target velocities in Encoder Ticks per Second
    private static final double TARGET_LAUNCH_VELOCITY = 800.0;

    public PushBallSubsystem(final HardwareMap hardwareMap, final String motorName, Telemetry telemetry) {
        // Initialize the single MotorEx instance for launcher
        this.launcherMotor = new MotorEx(hardwareMap, motorName);
        this.telemetry = telemetry;

        // Initialize planetary gear motor for pushing ball using DcMotorEx
        this.pushBall = hardwareMap.get(DcMotorEx.class, "pushBall");
        this.pushBall.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.pushBall.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Switch RunMode to Velocity control for launcherMotor
        this.launcherMotor.setRunMode(Motor.RunMode.VelocityControl);
        this.launcherMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
    }

    public void pushBall() {
        this.pushBall.setDirection(DcMotorEx.Direction.FORWARD);
        pushBall.setPower(1.0);
        telemetry.addData("Push Ball Motor", "Forward (power %.2f)", pushBall.getPower());
        telemetry.update();
    }

    public void reverse() {
        this.pushBall.setDirection(DcMotorEx.Direction.REVERSE);
        pushBall.setPower(1.0);
        telemetry.addData("Push Ball Motor", "Reverse (power %.2f)", pushBall.getPower());
        telemetry.update();
    }

    public void stopPushMotor() {
        pushBall.setPower(0);
        telemetry.addData("Push Ball Motor", "STOPPED (power %.2f)", pushBall.getPower());
        telemetry.update();
    }

    // Retained for backwards compatibility with existing OpModes
    public void stopServo() {
        stopPushMotor();
    }

    public double getVelocity() {
        return launcherMotor.getVelocity();
    }

    private void setVelocity(double ticksPerSecond) {
        launcherMotor.setVelocity(ticksPerSecond);
    }

    /**
     * Spins up the flywheel to the target launching velocity.
     */
    public void launch() {
        launcherMotor.setVelocity(TARGET_LAUNCH_VELOCITY);
    }

    /**
     * Stops all motors in the subsystem.
     */
    public void stop() {
        launcherMotor.stopMotor();
        stopPushMotor();
    }
}
