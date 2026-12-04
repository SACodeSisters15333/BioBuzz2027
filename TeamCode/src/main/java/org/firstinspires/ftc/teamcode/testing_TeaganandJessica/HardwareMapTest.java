package org.firstinspires.ftc.teamcode.testing_TeaganandJessica;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class HardwareMapTest {
    //MOTORS
    public DcMotor frontRight = null;
    public DcMotor frontLeft = null;
    public DcMotor backRight = null;
    public DcMotor backLeft = null;
    public DcMotor shooter = null;
    public DcMotor lift = null;

    //SERVOS
    public CRServo intake = null;
    public CRServo ramp = null;

    public HardwareMap hwm = null;
    public ElapsedTime timer = new ElapsedTime();

    public void init(HardwareMap HardwareMapTest) {
        hwm = HardwareMapTest;

        //Initialize Motors
        frontRight = hwm.get(DcMotor.class, "frontRight");
        frontLeft = hwm.get(DcMotor.class, "frontLeft");
        backRight = hwm.get(DcMotor.class, "backRight");
        backLeft = hwm.get(DcMotor.class, "backLeft");
        shooter = hwm.get(DcMotor.class, "shooter");

        //Intialize Servos
        intake = hwm.get(CRServo.class, "intake");
        ramp = hwm.get(CRServo.class, "ramp");

        //Set direction for motors and CRServos
        frontRight.setDirection(DcMotor.Direction.FORWARD);
        frontLeft.setDirection(DcMotor.Direction.FORWARD);
        backRight.setDirection(DcMotor.Direction.FORWARD);
        backLeft.setDirection(DcMotor.Direction.FORWARD);
        shooter.setDirection(DcMotor.Direction.FORWARD);
        lift.setDirection(DcMotor.Direction.FORWARD);

        intake.setDirection(CRServo.Direction.FORWARD);
        ramp.setDirection(CRServo.Direction.FORWARD);

        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        lift.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        //Set starting power
        frontRight.setPower(0);
        frontLeft.setPower(0);
        backRight.setPower(0);
        backLeft.setPower(0);

        shooter.setPower(0);
        lift.setPower(0);

        intake.setPower(0);
        ramp.setPower(0);

    } //end init()
    public Command shooter(double power, double time) {
        return Command.build()
                .setStart(() -> timer.reset())
                .setExecute(() -> shooter.setPower(power))
                .setDone(() -> timer.time() >= time)
                .setEnd(EndCondition -> shooter.setPower(0))
                .requiring(shooter);
    } //end shooter method
}
