package org.firstinspires.ftc.teamcode.subsystem;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class PushBallSubsystem extends SubsystemBase {
    private final CRServo pushBall;
    private final Telemetry telemetry;

    public PushBallSubsystem(final HardwareMap hardwareMap, Telemetry telemetry) {
        this.telemetry = telemetry;
        this.pushBall = hardwareMap.get(CRServo.class, "pushBall");
    }

    // Overload for backwards compatibility if instantiated with motorName string
    public PushBallSubsystem(final HardwareMap hardwareMap, final String motorName, Telemetry telemetry) {
        this(hardwareMap, telemetry);
    }

    public void pushBall() {
        telemetry.addData("Setting Servo power To 1", "");
        telemetry.update();
        pushBall.setPower(1.0);
        telemetry.addData("launcher servo", "power %.2f", pushBall.getPower());
        telemetry.update();
    }

    public void reverse() {
        telemetry.addData("Setting Servo power To -1", "");
        telemetry.update();
        pushBall.setPower(-1.0);
        telemetry.addData("launcher servo", "power %.2f", pushBall.getPower());
        telemetry.update();
    }

    public void stopServo() {
        pushBall.setPower(0);
        telemetry.addData("launcher servo", "power %.2f", pushBall.getPower());
        telemetry.update();
    }

    /**
     * Stops all servos in the subsystem.
     */
    public void stop() {
        stopServo();
    }
}
