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
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeB;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterPollen;
import org.firstinspires.ftc.teamcode.pedro.PedroConstants;


@Autonomous
public class AutonWaitButTwoTips extends OpMode {
    private ShooterPollen ShooterPollenFly;
    private IntakeB intakeb;
    private Intake intake;
    private Follower follower;


    private final PoseFactory poseFactory = PoseFactory.degrees();







    private final Pose start = poseFactory.of(59.2529, 132.6935, 90);
    private final Pose path1 = poseFactory.of(60.1203, 122.9601, 90);
    private final Pose point2Start = poseFactory.of(60.1203, 122.9601, 90);
    private final Pose point2 = poseFactory.of(52.3398, 121.3844, 90);
    private final Pose point3Start = poseFactory.of(52.3398, 121.3844, 90);
    private final Pose point3 = poseFactory.of(50.5016, 127.9, 90);
    private final Pose point4Start = poseFactory.of(50.5016, 128.2157, 90);
    private final Pose point4 = poseFactory.of(51.2993, 125.2892, 90);
    private final Pose point5Start = poseFactory.of(50.6131, 128.2157, 90);
    private final Pose point5 = poseFactory.of(61, 126, 90);
    private final Pose point5Control1 = poseFactory.of(47.6391, 108.2825, 0);
    private final Pose point6Start = poseFactory.of(61, 126, 90);
    private final Pose point6 = poseFactory.of(59.0893, 132.8549, 90);
    private final Pose point7Start = poseFactory.of(59.0893, 132.8549, 90);
    private final Pose point7 = poseFactory.of(14.99, 118.8375, 0);
    private final Pose point7Control1 = poseFactory.of(51.067, 115.2262, 0);




//    private ShooterPollen ShooterPollenFly;

    // Autonomous routine
    public Command autoRoutine() {

        return sequential(
                instant(() -> ShooterPollenFly.setGatePollenPos(0)),
                waitMs(5000),
                instant(() -> ShooterPollenFly.setMotorVelocity(1570)),
                waitMs(4500),
                instant(() -> intakeb.setMotorPower(1)),
                instant(() -> ShooterPollenFly.setGatePollenPos(0.2)), // openy open gatey gate
                waitMs(3000),
                instant(() -> ShooterPollenFly.setGatePollenPos(0)), // closey close gatey gate
                instant(() -> ShooterPollenFly.setMotorVelocity(0)), // stopy stop flyy fly
                instant(() -> intakeb.setMotorPower(-1)),
                waitMs(250),
                instant(() -> intakeb.setMotorPower(0)),
                follow(follower, path1()),
                instant(() -> intake.IntakeControl(0)),
                waitMs(250),
                follow(follower, path2()),
                follow(follower, path3()),
                instant(() -> intake.setMotorPower(1)),
                instant(() -> intakeb.setMotorPower(1)),
                waitMs(750),
                follow(follower, path4()),
                waitMs(750),
                follow(follower, path5()),
                instant (() -> intake.IntakeControl(0.7)),
                waitMs(300),
                follow(follower, path6()),
                instant(() -> ShooterPollenFly.setMotorVelocity(1580)),
                instant (() -> intake.setMotorPower(0)),
                instant (() -> intakeb.setMotorPower(0)),
                waitMs(4000),
                instant(() -> intakeb.setMotorPower(1)),
                instant(() -> ShooterPollenFly.setGatePollenPos(0.2)), // openy open gatey gate
                waitMs(4000),
                instant(() -> ShooterPollenFly.setGatePollenPos(0)), // closey close gatey gate
                instant(() -> ShooterPollenFly.setMotorVelocity(0)), // stopy stop flyy fly
                instant(() -> intakeb.setMotorPower(-1)),
                waitMs(250),
                instant(() -> intakeb.setMotorPower(0)),
                instant(() -> intake.IntakeControl(0.7)),
                follow(follower, path7()));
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
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }

    public Path path5() {
        return Paths.curve(point5Start, point5Control1, point5).linear(point5Start, point5);
    }

    public Path path6() {
        return Paths.line(point6Start, point6).linear(point6Start, point6);
    }

    public Path path7() {
        return Paths.curve(point7Start, point7Control1, point7).linear(point7Start, point7);
    }


//    private Intake intake;
//    private IntakeB intakeb;

    @Override
    public void init() {
        Scheduler.reset();
        follower = PedroConstants.create(hardwareMap);
//         intake = new Intake(hardwareMap);
//         intakeb = new IntakeB(hardwareMap);
//        ShooterPollenFly = new ShooterPollen(hardwareMap);
        follower.setPose(start);//sets the starting point of your Robot
        follower.update();
        intakeb = new IntakeB(hardwareMap);
        intake = new Intake(hardwareMap);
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




