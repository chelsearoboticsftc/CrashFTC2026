package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeB;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterPollen;
import org.firstinspires.ftc.teamcode.pedro.PedroConstants;

@Autonomous
@Disabled
public class AutonHivePickup extends OpMode {
    private ShooterPollen ShooterPollenFly;
    private IntakeB intakeb;
    private Intake Intake;
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();





    private final Pose start = poseFactory.of(56.2232, 9.0043, 270);
    private final Pose path1 = poseFactory.of(6.0063, 23.2784, 270);
    private final Pose point2Start = poseFactory.of(6.0063, 23.2784, 270);
    private final Pose point2 = poseFactory.of(5.8779, 11.9938, 270);
    private final Pose point3Start = poseFactory.of(5.8779, 11.9938, 270);
    private final Pose point3 = poseFactory.of(56.3024, 9.2487, 270);
    private final Pose point4Start = poseFactory.of(56.3024, 9.2487, 270);
    private final Pose point4 = poseFactory.of(12.7982, 94.8072, 270);
    private final Pose point4Control1 = poseFactory.of(4.3521, 34.3149, 0);

//    private ShooterPollen ShooterPollenFly;

    // Autonomous routine
    public Command autoRoutine() {

        return sequential(
                instant (() -> ShooterPollenFly.setMotorVelocity(1600)), // spinny spin flyy fly
                // instant (() -> ShooterPollenFly.setHoodPose(0.8)), // puty put uppy up hoody hood
                waitMs(2500),
                instant (() -> ShooterPollenFly.setGatePollenPos(0.2)),
                //instant (() -> intakeb.setMotorPower(1)), // runny run intakey take
                waitMs(1000),
                instant (() -> intakeb.setMotorPower(1)),
                waitMs(4000),
                instant (() -> ShooterPollenFly.setGatePollenPos(0)), // closey close gatey gate
                instant (() -> ShooterPollenFly.setMotorVelocity(800)), // stopy stop flyy fly
                instant (() -> intakeb.setMotorPower(-1)),
                waitMs(250),
                instant (() -> intakeb.setMotorPower(0)),
                waitMs(3000),
                follow(follower, path1()),
                instant (() ->  intakeb.setMotorPower(1)),
                instant (() -> Intake.setMotorPower(1)),
                follow(follower, path2()),
                waitMs(1500),
                follow(follower, path3()),
                instant (() -> Intake.setMotorPower(0)),
                instant (() -> ShooterPollenFly.setMotorVelocity(1600)), // spinny spin flyy fly
                // instant (() -> ShooterPollenFly.setHoodPose(0.8)), // puty put uppy up hoody hood
                waitMs(2500),
                instant (() -> ShooterPollenFly.setGatePollenPos(0)), // closey close gatey gate
                //instant (() -> intakeb.setMotorPower(1)), // runny run intakey take
                waitMs(1000),
                instant (() -> ShooterPollenFly.setGatePollenPos(0.2)), // openy open gatey gate
                instant (() -> intakeb.setMotorPower(1)),
                waitMs(4000),
                instant (() -> ShooterPollenFly.setGatePollenPos(0)), // closey close gatey gate
                instant (() -> ShooterPollenFly.setMotorVelocity(800)), // stopy stop flyy fly
                instant (() -> intakeb.setMotorPower(0)),
                follow(follower, path4()));


    }


    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.curve(point4Start, point4Control1, point4).linear(point4Start, point4);
    }





//    private Intake intake;
//    private IntakeB intakeb;

@Override
public void init() {
    Scheduler.reset();
    follower = PedroConstants.create(hardwareMap);
    follower.setPose(start);//sets the starting point of your Robot
    follower.update();
    intakeb = new IntakeB(hardwareMap);
    Intake = new Intake(hardwareMap);
    ShooterPollenFly = new ShooterPollen(hardwareMap);
}
@Override
public void start() {
    schedule(autoRoutine());
}
@Override
public void loop() {
    follower.update();
    Scheduler.execute();
}

@Override
public void stop() {
    OpModeStorage.autoEndPose = follower.pose(); //saves your position in that file
}
    }
