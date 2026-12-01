package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.StartEndCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.subsystem.PushBallSubsystem;

/**
 * Diagnostic OpMode to test PushBallSubsystem (Planetary Gear Motor & Launcher Motor).
 * 
 * Controls (Gamepad 1):
 * - Hold Y: Push Ball Forward
 * - Hold A: Push Ball Reverse
 * - Toggle X: Spin up Flywheel Launcher
 * - Press B: Emergency Stop all motors
 */
@TeleOp(name = "PushBall Test OpMode", group = "Diagnostics")
public class PushBallTestOpMode extends CommandOpMode {

    private PushBallSubsystem pushBallSubsystem;
    private GamepadEx gamepadEx;

    @Override
    public void initialize() {
        pushBallSubsystem = new PushBallSubsystem(hardwareMap, "launcher", telemetry);
        gamepadEx = new GamepadEx(gamepad1);

        // Hold Y to push ball forward, release to stop
        gamepadEx.getGamepadButton(GamepadKeys.Button.Y).whenHeld(
                new StartEndCommand(
                        pushBallSubsystem::pushBall,
                        pushBallSubsystem::stopPushMotor,
                        pushBallSubsystem
                )
        );

        // Hold A to reverse push motor, release to stop
        gamepadEx.getGamepadButton(GamepadKeys.Button.A).whenHeld(
                new StartEndCommand(
                        pushBallSubsystem::reverse,
                        pushBallSubsystem::stopPushMotor,
                        pushBallSubsystem
                )
        );

        // Toggle X to start/stop the flywheel launcher
        gamepadEx.getGamepadButton(GamepadKeys.Button.X).toggleWhenPressed(
                new StartEndCommand(
                        pushBallSubsystem::launch,
                        pushBallSubsystem::stop,
                        pushBallSubsystem
                )
        );

        // Press B to stop all subsystem motors
        gamepadEx.getGamepadButton(GamepadKeys.Button.B).whenPressed(
                pushBallSubsystem::stop
        );

        register(pushBallSubsystem);

        telemetry.addData("PushBall Test", "Initialized");
        telemetry.addData("Controls", "Hold Y = Forward | Hold A = Reverse | Toggle X = Launcher | B = Stop");
        telemetry.update();
    }

    @Override
    public void run() {
        gamepadEx.readButtons();
        super.run();
        telemetry.update();
    }
}
