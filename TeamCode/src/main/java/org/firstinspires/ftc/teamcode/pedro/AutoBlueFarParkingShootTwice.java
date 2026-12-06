package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.CommandBuilder;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.repeat;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystem.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.PushBallSubsystem;

@Autonomous(name = "AutoBlueFarParkingShootTwice", group = "Autonomous")
public class AutoBlueFarParkingShootTwice extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 270);
    private final Pose path1 = poseFactory.of(20.1196, 8.3738, 180);
    private final Pose path1Control1 = poseFactory.of(36.6723, 22.7755, 0);
    private final Pose point2Start = poseFactory.of(20.1196, 8.3738, 180);
    private final Pose point2 = poseFactory.of(8.8338, 8.4956, 180);
    private final Pose point3Start = poseFactory.of(8.8338, 8.4956, 180);
    private final Pose point3 = poseFactory.of(63.1516, 131.8837, 90);
    private final Pose point3Control1 = poseFactory.of(26.658, 44.455, 0);
    private final Pose point3Control2 = poseFactory.of(14.4869, 102.2435, 0);
    private final Pose point4Start = poseFactory.of(63.1516, 131.8837, 90);
    private final Pose point4 = poseFactory.of(8.6667, 118.5968, 0);
    private final Pose point4Control1 = poseFactory.of(37.4129, 109.587, 0);
    private FlywheelSubsystem flywheelSubsystem;
    private PushBallSubsystem pushBallSubsystem;
    private IntakeSubsystem intakeSubsystem;

    private Path lastPath = null;

    private static final int SHOTS = 4;
    // The main loop shows this every pass, because telemetry.update() clears old data.
    private String status = "Waiting";
    private int shotNumber = 0;

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                launchPollensCommand(),
                setStatus("Following path1"),
                follow(follower, path1()),
                setStatus("Following path2"),
                follow(follower, path2()),
                intakePollens(),
                setStatus("Following path3"),
                follow(follower, path3()),
                launchPollensCommand(),
                setStatus("Following path4"),
                follow(follower, path4()),
                setStatus("Autonomous complete")
        );
    }

    // Change the status line on the Driver Station.
    private Command setStatus(String message) {
        return instant(() -> status = message);
    }

    // Spin up the flywheel and fire 4 pollens. It uses waitMs instead of sleep,
    // so the loop keeps running and the follower keeps updating.
    public Command launchPollensCommand() {
        return sequential(
                instant(() -> {
                    shotNumber = 0;
                    status = "Starting intake & spinning up launcher...";
                    intakeSubsystem.in();       // Start intake motor
                    flywheelSubsystem.launch(); // Spin up launcher flywheel
                }),
                waitMs(1500),                   // Spin-up time
                repeat(
                        sequential(
                                instant(() -> {
                                    shotNumber++;
                                    status = String.format("Firing pollen ball %d of %d", shotNumber, SHOTS);
                                    pushBallSubsystem.pushBall();
                                }),
                                waitMs(500),    // Push servo run time
                                instant(() -> pushBallSubsystem.stopServo()),
                                waitMs(700)     // Flywheel recovery time between shots
                        ),
                        SHOTS
                ),
                instant(() -> {
                    flywheelSubsystem.stop();
                    pushBallSubsystem.stop();
                    intakeSubsystem.stop();
                    status = "Launch sequence complete.";
                })
        );
    }

    // Run the intake for 5 seconds after path2 ends, then stop it.
    // waitMs does not block the loop, so the follower keeps updating.
    public Command intakePollens() {
        return sequential(
                instant(() -> {
                    status = "Intaking pollens";
                    intakeSubsystem.in();
                }),
                waitMs(5000),
                instant(() -> intakeSubsystem.stop())
        );
    }

    public Command afterPickPollens() {
        return sequential(
                follow(follower, path3()
                    ));
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        flywheelSubsystem = new FlywheelSubsystem(hardwareMap, "launcher", telemetry);
        pushBallSubsystem = new PushBallSubsystem(hardwareMap, telemetry);
        intakeSubsystem = new IntakeSubsystem(hardwareMap, telemetry);

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();
            telemetry.addData("Status", status);
            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
                lastPath = follower.currentPath();
            }
            telemetry.update();
        }
        intakeSubsystem.stop();
        flywheelSubsystem.stop();
        pushBallSubsystem.stop();
    }

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3Control2, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }
}
