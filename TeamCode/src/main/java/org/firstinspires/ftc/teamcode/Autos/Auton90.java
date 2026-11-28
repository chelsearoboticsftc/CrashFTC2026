package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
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
import org.firstinspires.ftc.teamcode.pedro.PedroConstants;

@Autonomous
public class Auton90 extends OpMode {
//    private ShooterPollen ShooterPollenFly;
//    private IntakeB intakeb;
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();




    private final Pose start = poseFactory.of(57, 10, 180);
    private final Pose path1 = poseFactory.of(57, 10, 90);


//    private ShooterPollen ShooterPollenFly;

    // Autonomous routine
    public Command autoRoutine() {

        return sequential(
                follow(follower, path1()));

    }



    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }






//    private Intake intake;
//    private IntakeB intakeb;

@Override
public void init() {
    Scheduler.reset();
    follower = PedroConstants.create(hardwareMap);
    follower.setPose(start);//sets the starting point of your Robot
    follower.update();
//    intakeb = new IntakeB(hardwareMap);
//    ShooterPollenFly = new ShooterPollen(hardwareMap);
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
