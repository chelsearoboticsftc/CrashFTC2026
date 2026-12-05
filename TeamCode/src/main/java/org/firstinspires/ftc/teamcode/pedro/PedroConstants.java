package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class PedroConstants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("fr");
        c.backLeftName.set("bl");
        c.backRightName.set("br");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
      //Program
        c.xPodOffset.set(6.25);
        c.yPodOffset.set(-7.0);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.40205823029212384);
                Controller secondaryTranslationalForward = Controller.proportional(0.14854977289916613);
                Controller primaryTranslationalLateral = Controller.proportional(0.6423756500726339);
                Controller secondaryTranslationalLateral = Controller.proportional(0.23734063810834338);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2, primaryTranslationalLateral));


                c.coast.set(Controller.proportionalFeedforward(	0.015159719538000969));
                c.brake.set(Controller.proportionalFeedforward(	0.012885761607300823));

                c.headingFeedback.set(Controller.proportional(2.5)); //5.137042529546562 originally, keep at 2.5!!
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.03762179787350223, 0.00907943383173229));

                c.linearBrakeCoefficients.set(Matrix.diag(0.10931257222075591, 0.034756235677052875));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0015265577767344472, 0.0023006145228207093));

                c.maxAchievableForwardVelocity.set(63.4992789716371);
                c.maxAchievableStrafeVelocity.set(49.81496489586727);
                c.naturalForwardDeceleration.set(50.34117129231633);
                c.naturalStrafeDeceleration.set(88.6527923281124);
                c.headingDriveRatio.set(0.7);

            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
