package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.StartEndCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.subsystem.FlywheelSubsystem;

/**
 * Diagnostic OpMode to test FlywheelSubsystem (Flywheel Motor, Gate Continuous Servo, & Indicator LEDs).
 * 
 * Controls (Gamepad 1):
 * - Toggle A: Start / Stop Flywheel Launcher
 * - Press Y: Run Gate Forward (Open)
 * - Press X: Run Gate Reverse (Close)
 * - Hold B: Open Gate while held, Stop when released
 * - Press D-Pad Up: Increment Gate Power (+0.1)
 * - Press D-Pad Down: Decrement Gate Power (-0.1)
 */
@TeleOp(name = "Flywheel Test OpMode", group = "Diagnostics")
public class FlywheelTestOpMode extends CommandOpMode {

    private FlywheelSubsystem flywheelSubsystem;
    private GamepadEx gamepadEx;

    @Override
    public void initialize() {
//        flywheelSubsystem = new FlywheelSubsystem(hardwareMap, "launcher", telemetry);
//        gamepadEx = new GamepadEx(gamepad1);
//
//        // Toggle A to start / stop Flywheel Launcher
//        gamepadEx.getGamepadButton(GamepadKeys.Button.A).toggleWhenPressed(
//                new StartEndCommand(
//                        flywheelSubsystem::launch,
//                        flywheelSubsystem::stop,
//                        flywheelSubsystem
//                )
//        );
//
//        // Press Y to open gate
//        gamepadEx.getGamepadButton(GamepadKeys.Button.Y).whenPressed(
//                flywheelSubsystem::closeGate
//        );
//
//        // Press X to close gate
//        gamepadEx.getGamepadButton(GamepadKeys.Button.X).whenPressed(
//                flywheelSubsystem::openGate
//        );
//
//        // Hold B to open gate, stop when released
//        gamepadEx.getGamepadButton(GamepadKeys.Button.B).whenHeld(
//                new StartEndCommand(
//                        flywheelSubsystem::openGate,
//                        flywheelSubsystem::stopGate,
//                        flywheelSubsystem
//                )
//        );
//
//        // D-Pad Up to step gate power up by 0.1
//        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(() -> {
//            double newPower = Math.min(1.0, flywheelSubsystem.getGatePower() + 0.1);
//            flywheelSubsystem.setGatePower(newPower);
//        });
//
//        // D-Pad Down to step gate power down by 0.1
//        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(() -> {
//            double newPower = Math.max(-1.0, flywheelSubsystem.getGatePower() - 0.1);
//            flywheelSubsystem.setGatePower(newPower);
//        });
//
//        register(flywheelSubsystem);
//
//        telemetry.addData("Flywheel Test", "Initialized");
//        telemetry.addData("Controls", "Toggle A = Launch | Y = Open | X = Close | Hold B = Open/Stop Gate");
//        telemetry.update();
    }

    @Override
    public void run() {
        gamepadEx.readButtons();
        super.run();
        telemetry.update();
    }
}
