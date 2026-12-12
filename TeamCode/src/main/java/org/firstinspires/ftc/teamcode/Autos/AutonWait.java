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
import org.firstinspires.ftc.teamcode.Subsystems.IntakeB;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterPollen;
import org.firstinspires.ftc.teamcode.pedro.PedroConstants;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;


@Autonomous
public class AutonWait extends OpMode {
    private ShooterPollen ShooterPollenFly;
    private IntakeB intakeb;
    private Intake intake;
    private Follower follower;


    private final PoseFactory poseFactory = PoseFactory.degrees();







    private final Pose start = poseFactory.of(59.2529, 132.6935, 90);
    private final Pose path1 = poseFactory.of(60.1203, 122.9601, 90);
    private final Pose point2 = poseFactory.of(52.3398, 121.3844, 90);
    private final Pose point3 = poseFactory.of(51.9025, 127, 90);
    private final Pose point4 = poseFactory.of(32.5583, 123.614, 90);
    private final Pose point5 = poseFactory.of(13.2154, 116.4497, 0);




//    private ShooterPollen ShooterPollenFly;

    // Autonomous routine
    public Command autoRoutine() {

        return sequential(
                instant (() -> ShooterPollenFly.setGatePollenPos(0)),
//                waitMs(8000),
                instant (() -> ShooterPollenFly.setMotorVelocity(1580)),
                waitMs(5000),
                instant (() -> intakeb.setMotorPower(1)),
                instant (() -> ShooterPollenFly.setGatePollenPos(0.2)), // openy open gatey gate
                waitMs(4500),
                instant (() -> ShooterPollenFly.setGatePollenPos(0)), // closey close gatey gate
                instant (() -> ShooterPollenFly.setMotorVelocity(0)), // stopy stop flyy fly
                instant (() -> intakeb.setMotorPower(-1)),
                waitMs(250),
                instant(() -> intakeb.setMotorPower(0)),
                follow(follower, path1()),
                instant (() -> intake.IntakeControl(0)),
                follow(follower, path2()),
                follow(follower, path3()),
                instant (() -> intake.setMotorPower(1)),
                waitMs(3000),
                follow(follower, path4()),
                follow(follower, path5()),
                instant (() -> intake.IntakeControl(0.7)));





    }



    public Path path1() {
        return Paths.line(start, path1).constant(path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }

    public Path path5() {
        return Paths.line(point4, point5).constant(point5);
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




