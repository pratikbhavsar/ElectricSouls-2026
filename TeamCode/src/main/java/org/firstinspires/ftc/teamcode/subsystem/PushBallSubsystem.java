package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class PushBallSubsystem extends SubsystemBase {
    private final DcMotorEx pushBall;
    private final Telemetry telemetry;

    public PushBallSubsystem(final HardwareMap hardwareMap, Telemetry telemetry) {
        this.telemetry = telemetry;

        // Initialize planetary gear motor for pushing ball using DcMotorEx
        this.pushBall = hardwareMap.get(DcMotorEx.class, "pushBall");
        this.pushBall.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        this.pushBall.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    // Overload for backwards compatibility if instantiated with motorName string
    public PushBallSubsystem(final HardwareMap hardwareMap, final String motorName, Telemetry telemetry) {
        this(hardwareMap, telemetry);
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

    /**
     * Stops all motors in the subsystem.
     */
    public void stop() {
        stopPushMotor();
    }
}
