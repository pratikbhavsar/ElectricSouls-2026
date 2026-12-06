package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystem.FlywheelSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystem.PushBallSubsystem;

@Autonomous(name = "AutoBlueFarParking", group = "Autonomous")
public class AutoBlueFarParking extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 270);
    private final Pose path1 = poseFactory.of(9.0018, 95.2952, 0);
    private final Pose path1Control1 = poseFactory.of(20.7344, 26.2206, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        this.launchPollens();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }
    protected void launchPollens() {
        FlywheelSubsystem flywheelSubsystem = new FlywheelSubsystem(hardwareMap, "launcher", telemetry);
        PushBallSubsystem pushBallSubsystem = new PushBallSubsystem(hardwareMap, telemetry);
        IntakeSubsystem intakeSubsystem = new IntakeSubsystem(hardwareMap, telemetry);

        telemetry.addData("Status", "Starting intake & spinning up launcher...");
        telemetry.update();

        intakeSubsystem.in();       // Start intake motor and servos
        flywheelSubsystem.launch(); // Spin up launcher flywheel
        sleep(1500);                 // Spin-up time

        int shots = 4;
        for (int i = 0; i < shots; i++) {
            ElapsedTime waitTimer = new ElapsedTime();
            waitTimer.reset();

            telemetry.addData("Status", "Firing pollen ball %d of %d", i + 1, shots);
            telemetry.update();

            pushBallSubsystem.pushBall();
            sleep(500);  // Push servo run time
            pushBallSubsystem.stopServo();
            sleep(700);  // Flywheel recovery time between shots
        }

        flywheelSubsystem.stop();
        pushBallSubsystem.stop();
        intakeSubsystem.stop(); // Stop intake when done launching
        telemetry.addData("Status", "Launch sequence complete.");
        telemetry.update();
    }

}
