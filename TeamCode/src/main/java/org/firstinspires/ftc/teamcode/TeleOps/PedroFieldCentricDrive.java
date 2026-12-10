package org.firstinspires.ftc.teamcode.TeleOps;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterConstantNectar;
//import org.firstinspires.ftc.teamcode.Subsystems.Limelight;
import org.firstinspires.ftc.teamcode.pedro.PedroConstants;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterNectar;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterPollen;
import org.firstinspires.ftc.teamcode.Subsystems.IntakeB;
//import org.firstinspires.ftc.teamcode.Subsystems.ShooterNectar;
import org.firstinspires.ftc.teamcode.Subsystems.ShooterConstantNectar;

@TeleOp(name = "PFC Drive")
public class PedroFieldCentricDrive extends OpMode {

    private Intake intake;
    private IntakeB intakeb;


    private ShooterNectar ShooterNectarFly;

    private ShooterPollen ShooterPollenFly;
    private boolean intakedB;

    double GatePollenPos;
    double IntakeControlPos;
    double HoodPos;
    private Follower follower;


    @Override
    public void start() {
        follower.setPose(new Pose(0,0,0));
        follower.update();
        GatePollenPos = 0;
        intakedB = true;
        IntakeControlPos = 0;

    }

    @Override
    public void init() {
        follower = PedroConstants.create(hardwareMap);
        intake = new Intake(hardwareMap);
        intakeb = new IntakeB(hardwareMap);
        ShooterPollenFly = new ShooterPollen(hardwareMap);
        ShooterPollenFly.setGatePollenPos(0);
        ShooterNectarFly = new ShooterNectar(hardwareMap);
        ShooterNectarFly.setGateNectarPos(0);
    }

    @Override
    public void loop() {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                follower.pose().heading()
        );
        follower.manual(powers);
        follower.update();
        // relocalise button
        if (gamepad1.startWasPressed()) {
            Pose Aura = new Pose(0, 0, Math.toRadians(0));
            // On the fly Pose creation, Only accepts radians for heading
            follower.setPose(Aura); // overrides our pose
        }

        Pose robotPose = follower.pose(); // returns a Pose object
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
        telemetry.addData("Servo Position", ShooterPollenFly.getGatePollenPos());
        telemetry.addData("Shooter Vel", ShooterPollenFly.getVelocity());
        telemetry.addData("Hood Pos", ShooterPollenFly.getHoodPose());
        telemetry.update();

        // Intake stuff


        if (gamepad2.aWasPressed()) {
            intake.setMotorPower(1);
            intakeb.setMotorPower(1);
            intake.IntakeControl(1);
        }

        if (gamepad2.aWasReleased()) {
            intake.setMotorPower(0);
            intakeb.setMotorPower(0);
            intake.IntakeControl(0);
        }

       // takey outy stuff

        if (gamepad2.bWasPressed()) {
            intakeb.setMotorPower(-1);
            intake.setMotorPower(-1);
            intake.IntakeControl(1);
        }


        if (gamepad2.bWasReleased()) {
            intakeb.setMotorPower(0);
            intake.setMotorPower(0);
            intake.IntakeControl(.8);
        }

        // Shooter stuff

        if (gamepad2.backWasPressed()) {
            ShooterPollenFly.setMotorVelocity(0);
            ShooterNectarFly.setMotorVelocity(0);

        }


        if (gamepad2.dpad_down) {
          ShooterPollenFly.setHoodPose(1);
        }
        if (gamepad2.dpad_up) {
            ShooterPollenFly.setHoodPose(0.8);
        }
//        if (gamepad2.leftTriggerWasPressed()) {
//            ShooterNectarFly.setMotorVelocity(1375);
//        }
//        if (gamepad2.leftTriggerWasReleased()) {
//            ShooterNectarFly.setMotorVelocity(800);
//        }

        if (gamepad2.rightBumperWasPressed()) {
            ShooterPollenFly.setGatePollenPos(0.2);
        }

        if (gamepad2.rightBumperWasReleased()) {
            ShooterPollenFly.setGatePollenPos(0);
        }

        if (gamepad2.rightTriggerWasPressed()) {
            ShooterPollenFly.setMotorVelocity(1600);
        }

        if (gamepad2.rightTriggerWasReleased()) {
            ShooterPollenFly.setMotorVelocity(800);
        }
        if (gamepad2.leftBumperWasPressed()) {
            ShooterNectarFly.setGateNectarPos(0.2);
        }
        if (gamepad2.leftBumperWasReleased()) {
            ShooterNectarFly.setGateNectarPos(0);
        }


        // Intake B


        if (gamepad2.xWasPressed()) {
            intakeb.setMotorPower(1);
            }

        if (gamepad2.xWasReleased()) {
            intakeb.setMotorPower(0);
        }


        }
    }
