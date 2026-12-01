package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.StartEndCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.subsystem.FlywheelSubsystem;

/**
 * Diagnostic OpMode to test FlywheelSubsystem (Flywheel Motor, Gate Servo, & Indicator LEDs).
 * 
 * Controls (Gamepad 1):
 * - Toggle A: Start / Stop Flywheel Launcher
 * - Press Y: Rotate Gate 180° Anti-Clockwise
 * - Press X: Rotate Gate back to 0°
 * - Hold B: Open Gate while held, Close when released
 * - Press D-Pad Up: Increment Gate Position (+0.1)
 * - Press D-Pad Down: Decrement Gate Position (-0.1)
 */
@TeleOp(name = "Flywheel Test OpMode", group = "Diagnostics")
public class FlywheelTestOpMode extends CommandOpMode {

    private FlywheelSubsystem flywheelSubsystem;
    private GamepadEx gamepadEx;

    @Override
    public void initialize() {
        flywheelSubsystem = new FlywheelSubsystem(hardwareMap, "launcher", telemetry);
        gamepadEx = new GamepadEx(gamepad1);

        // Toggle A to start / stop Flywheel Launcher
        gamepadEx.getGamepadButton(GamepadKeys.Button.A).toggleWhenPressed(
                new StartEndCommand(
                        flywheelSubsystem::launch,
                        flywheelSubsystem::stop,
                        flywheelSubsystem
                )
        );

        // Press Y to rotate Gate 180 degrees Anti-Clockwise
        gamepadEx.getGamepadButton(GamepadKeys.Button.Y).whenPressed(
                flywheelSubsystem::rotate180Anticlockwise
        );

        // Press X to rotate Gate back to 0 degrees
        gamepadEx.getGamepadButton(GamepadKeys.Button.X).whenPressed(
                flywheelSubsystem::rotate0Degrees
        );

        // Hold B to open gate, close when released
        gamepadEx.getGamepadButton(GamepadKeys.Button.B).whenHeld(
                new StartEndCommand(
                        flywheelSubsystem::openGate,
                        flywheelSubsystem::closeGate,
                        flywheelSubsystem
                )
        );

        // D-Pad Up to step gate position up by 0.1
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(() -> {
            double newPos = Math.min(1.0, flywheelSubsystem.getGatePosition() + 0.1);
            flywheelSubsystem.setGatePosition(newPos);
        });

        // D-Pad Down to step gate position down by 0.1
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(() -> {
            double newPos = Math.max(0.0, flywheelSubsystem.getGatePosition() - 0.1);
            flywheelSubsystem.setGatePosition(newPos);
        });

        register(flywheelSubsystem);

        telemetry.addData("Flywheel Test", "Initialized");
        telemetry.addData("Controls", "Toggle A = Launch | Y = 180° | X = 0° | Hold B = Open/Close Gate");
        telemetry.update();
    }

    @Override
    public void run() {
        gamepadEx.readButtons();
        super.run();
        telemetry.update();
    }
}
