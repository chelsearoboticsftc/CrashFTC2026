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
        c.xPodOffset.set(-6.25);
        c.yPodOffset.set(-7.0);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.33018679111310143);
                Controller secondaryTranslationalForward = Controller.proportional(0.1219951968960748);
                Controller primaryTranslationalLateral = Controller.proportional(0.5944192169218646);
                Controller secondaryTranslationalLateral = Controller.proportional(0.21962101741196254);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));


                c.coast.set(Controller.proportionalFeedforward(	0.013108795142731714));
                c.brake.set(Controller.proportionalFeedforward(	0.011142475871321957));

                c.headingFeedback.set(Controller.proportional(2.5)); //5.137042529546562 originally, keep at 2.5!!
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04628569303744622, 0.006785614491121704));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11386631667873357, 0.05675201174714482));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0010556019201193852, 0.001895972726941));

                c.maxAchievableForwardVelocity.set(79.85477236655302);
                c.maxAchievableStrafeVelocity.set(60.59872979971488);
                c.naturalForwardDeceleration.set(38.56900924679771);
                c.naturalStrafeDeceleration.set(71.800739131792);
               // c.headingDriveRatio.set(0.7);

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
