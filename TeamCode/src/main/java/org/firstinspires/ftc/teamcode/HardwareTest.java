package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


/*
 *  HARDWARE TEST PROGRAM
 *  4 Motors, 2 Standard Servos, 2 Continuous Rotation Servos
 *
 *  STEP 1: SET UP THE ROBOT CONFIGURATION
 *  On the Driver Station, open Configure Robot and add each device.
 *  The names must match EXACTLY, including capital letters:
 *
 *      Motors ................. testMotor1, testMotor2, testMotor3, testMotor4
 *      Standard servos ........ testServo1, testServo2
 *      Continuous rotation .... testCRServo1, testCRServo2
 *
 *  A continuous rotation servo must be added as a "Continuous Rotation Servo".
 *  A standard servo must be added as a "Servo".
 *  Choosing the wrong type causes an error.
 *
 *  STEP 2: CHOOSE WHAT TO TEST
 *  In the "WHAT DO YOU WANT TO TEST?" section, change true to false
 *  for any device that is not connected. A device set to false does
 *  not need to be in the configuration.
 *
 *  STEP 3: BUILD AND RUN
 *  Click the wrench "Build Everything" button.
 *  On the Driver Station,
 *  select "Hardware Test" under TeleOp, press INIT, then press Play.
 *
 *  CONTROLS (Gamepad 1)
 *      A button ............... testMotor1 ON / OFF (press once to start, again to stop)
 *      B button ............... testMotor2 ON / OFF (press once to start, again to stop)

 *      X button ............... testCRServo1 ON / OFF (press once to start, again to stop)
 *      Y button ............... testCRServo2 ON / OFF (press once to start, again to stop)

 *      Left trigger ........... testMotor3 (push harder for more speed)
 *      Right trigger .......... testMotor4 (push harder for more speed)

 *      D-pad up / down ........ testServo1 moves to MAX / MIN position
 *      D-pad right / left ..... testServo2 moves to MAX / MIN position
 *
 */

@TeleOp(name = "Hardware Test", group = "Testing")

public class HardwareTest extends LinearOpMode {

    // WHAT DO YOU WANT TO TEST?  (true = test, false = skip)

    private static final boolean TEST_MOTOR_1    = false;
    private static final boolean TEST_MOTOR_2    = false;
    private static final boolean TEST_MOTOR_3    = false;
    private static final boolean TEST_MOTOR_4    = false;

    private static final boolean TEST_SERVO_1    = false;
    private static final boolean TEST_SERVO_2    = false;

    private static final boolean TEST_CR_SERVO_1 = true;
    private static final boolean TEST_CR_SERVO_2 = false;

    // DIRECTIONS  (if a device spins or moves the wrong way,
    // change FORWARD to REVERSE for that device)

    private static final DcMotorSimple.Direction MOTOR_1_DIRECTION    = DcMotorSimple.Direction.FORWARD;
    private static final DcMotorSimple.Direction MOTOR_2_DIRECTION    = DcMotorSimple.Direction.FORWARD;
    private static final DcMotorSimple.Direction MOTOR_3_DIRECTION    = DcMotorSimple.Direction.FORWARD;
    private static final DcMotorSimple.Direction MOTOR_4_DIRECTION    = DcMotorSimple.Direction.FORWARD;

    private static final DcMotorSimple.Direction CR_SERVO_1_DIRECTION = DcMotorSimple.Direction.FORWARD;
    private static final DcMotorSimple.Direction CR_SERVO_2_DIRECTION = DcMotorSimple.Direction.FORWARD;

    private static final Servo.Direction         SERVO_1_DIRECTION    = Servo.Direction.FORWARD;
    private static final Servo.Direction         SERVO_2_DIRECTION    = Servo.Direction.FORWARD;

    // POWER FOR THE ON/OFF DEVICES  (0.0 = stopped, 1.0 = full power)
    // Use a negative number to spin in reverse

    private static final double MOTOR_1_POWER    = 0.5;
    private static final double MOTOR_2_POWER    = 0.5;

    private static final double CR_SERVO_1_POWER = 1.0;
    private static final double CR_SERVO_2_POWER = 1.0;



    // STANDARD SERVO POSITIONS  (any number from 0.0 to 1.0)
    // Change these numbers to test different positions.


    private static final double SERVO_1_MIN  = 0.0;
    private static final double SERVO_1_MAX = 1.0;
    private static final double SERVO_2_MIN  = 0.0;
    private static final double SERVO_2_MAX = 1.0;

    // The devices
    // DO NOT CHANGE -
    // use these names in the Driver Hub Config File

    private DcMotor testMotor1;
    private DcMotor testMotor2;
    private DcMotor testMotor3;
    private DcMotor testMotor4;

    private Servo testServo1;
    private Servo testServo2;

    private CRServo testCRServo1;
    private CRServo testCRServo2;

    // These variables remember whether each ON/OFF device is running right now.

    private boolean motor1On = false;
    private boolean motor2On = false;
    private boolean crServo1On = false;
    private boolean crServo2On = false;

    // These variables remember if a button was already down during the last loop.
    // Without them, holding a button would flip the device on and off many times a second.

    private boolean aWasPressed = false;
    private boolean bWasPressed = false;

    private boolean xWasPressed = false;
    private boolean yWasPressed = false;

    @Override

    public void runOpMode() {

        // SET UP: connect to each device  being tested

        if (TEST_MOTOR_1) {
            testMotor1 = hardwareMap.get(DcMotor.class, "testMotor1");
            testMotor1.setDirection(MOTOR_1_DIRECTION);
        } //ends if TEST_MOTOR_1

        if (TEST_MOTOR_2) {
            testMotor2 = hardwareMap.get(DcMotor.class, "testMotor2");
            testMotor2.setDirection(MOTOR_2_DIRECTION);
        } //ends if TEST_MOTOR_2

        if (TEST_MOTOR_3) {
            testMotor3 = hardwareMap.get(DcMotor.class, "testMotor3");
            testMotor3.setDirection(MOTOR_3_DIRECTION);
        } //ends if TEST_MOTOR_3

        if (TEST_MOTOR_4) {
            testMotor4 = hardwareMap.get(DcMotor.class, "testMotor4");
            testMotor4.setDirection(MOTOR_4_DIRECTION);
        } //ends if TEST_MOTOR_4


        if (TEST_SERVO_1) {
            testServo1 = hardwareMap.get(Servo.class, "testServo1");
            testServo1.setDirection(SERVO_1_DIRECTION);
        } //ends if TEST_SERVO_1

        if (TEST_SERVO_2) {
            testServo2 = hardwareMap.get(Servo.class, "testServo2");
            testServo2.setDirection(SERVO_2_DIRECTION);
        } //ends if TEST_SERVO_2


        if (TEST_CR_SERVO_1) {
            testCRServo1 = hardwareMap.get(CRServo.class, "testCRServo1");
            testCRServo1.setDirection(CR_SERVO_1_DIRECTION);
        } //ends if TEST_CR_SERVO_1

        if (TEST_CR_SERVO_2) {
            testCRServo2 = hardwareMap.get(CRServo.class, "testCRServo2");
            testCRServo2.setDirection(CR_SERVO_2_DIRECTION);
        } //ends if TEST_CR_SERVO_2

        telemetry.addData("Status", "Ready. Press Play.");
        telemetry.update();

        waitForStart();

        // Standard servos move to their MIN position when Play is pressed

        if (TEST_SERVO_1) testServo1.setPosition(SERVO_1_MIN);
        if (TEST_SERVO_2) testServo2.setPosition(SERVO_2_MIN);

        // MAIN COMMAND LOOP: repeats until Stop is pressed

        while (opModeIsActive()) {

            // MOTOR 1: A button toggles ON / OFF

            if (TEST_MOTOR_1) {
                if (gamepad1.a && !aWasPressed) {
                    motor1On = !motor1On;          // flip between true and false
                } //ends if A button newly pressed

                aWasPressed = gamepad1.a;

                if (motor1On) {
                    testMotor1.setPower(MOTOR_1_POWER);
                } else {
                    testMotor1.setPower(0);
                } //ends if motor1On / else

                telemetry.addData("Motor 1 (A)", motor1On ? "ON" : "OFF");

            } //ends if TEST_MOTOR_1

            //  MOTOR 2: B button toggles ON / OFF

            if (TEST_MOTOR_2) {
                if (gamepad1.b && !bWasPressed) {
                    motor2On = !motor2On;
                } //ends if B button newly pressed

                bWasPressed = gamepad1.b;

                if (motor2On) {
                    testMotor2.setPower(MOTOR_2_POWER);
                } else {
                    testMotor2.setPower(0);
                } //ends if motor2On / else

                telemetry.addData("Motor 2 (B)", motor2On ? "ON" : "OFF");

            } //ends if TEST_MOTOR_2

            // MOTOR 3: left trigger controls SPEED

            if (TEST_MOTOR_3) {
                double motor3Power = gamepad1.left_trigger;   // 0.0 (not pressed) to 1.0 (all the way)
                testMotor3.setPower(motor3Power);
                telemetry.addData("Motor 3 (left trigger)", "%.2f", motor3Power);
            } //ends if TEST_MOTOR_3

            // MOTOR 4: right trigger controls SPEED

            if (TEST_MOTOR_4) {
                double motor4Power = gamepad1.right_trigger;
                testMotor4.setPower(motor4Power);
                telemetry.addData("Motor 4 (right trigger)", "%.2f", motor4Power);
            } //ends if TEST_MOTOR_4

            // CONTINUOUS ROTATION SERVO 1: X button toggles ON / OFF

            if (TEST_CR_SERVO_1) {
                if (gamepad1.x && !xWasPressed) {
                    crServo1On = !crServo1On;
                } //ends if X button newly pressed

                xWasPressed = gamepad1.x;

                if (crServo1On) {
                    testCRServo1.setPower(CR_SERVO_1_POWER);
                } else {
                    testCRServo1.setPower(0);
                } //ends if crServo1On / else

                telemetry.addData("CR Servo 1 (X)", crServo1On ? "ON" : "OFF");

            } //ends if TEST_CR_SERVO_1

            // CONTINUOUS ROTATION SERVO 2: Y button toggles ON / OFF

            if (TEST_CR_SERVO_2) {
                if (gamepad1.y && !yWasPressed) {
                    crServo2On = !crServo2On;
                } //ends if Y button newly pressed

                yWasPressed = gamepad1.y;

                if (crServo2On) {
                    testCRServo2.setPower(CR_SERVO_2_POWER);
                } else {
                    testCRServo2.setPower(0);
                } //ends if crServo2On / else
                telemetry.addData("CR Servo 2 (Y)", crServo2On ? "ON" : "OFF");
            } //ends if TEST_CR_SERVO_2

            // STANDARD SERVO 1: D-pad up = MAX, D-pad down = MIN

            if (TEST_SERVO_1) {
                if (gamepad1.dpad_up) {
                    testServo1.setPosition(SERVO_1_MAX);
                } //ends if dpad_up

                if (gamepad1.dpad_down) {
                    testServo1.setPosition(SERVO_1_MIN);
                } //ends if dpad_down

                telemetry.addData("Servo 1 (D-pad up/down)", "%.2f", testServo1.getPosition());

            } //ends if TEST_SERVO_1

            // STANDARD SERVO 2: D-pad right = MAX, D-pad left = MIN

            if (TEST_SERVO_2) {
                if (gamepad1.dpad_right) {
                    testServo2.setPosition(SERVO_2_MAX);
                } //ends if dpad_right

                if (gamepad1.dpad_left) {
                    testServo2.setPosition(SERVO_2_MIN);
                } //ends if dpad_left

                telemetry.addData("Servo 2 (D-pad right/left)", "%.2f", testServo2.getPosition());

            } //ends if TEST_SERVO_2

            telemetry.update();

        } //ends while opModeIsActive

        //  STOP: turn everything off when the program ends

        if (TEST_MOTOR_1) testMotor1.setPower(0);
        if (TEST_MOTOR_2) testMotor2.setPower(0);
        if (TEST_MOTOR_3) testMotor3.setPower(0);
        if (TEST_MOTOR_4) testMotor4.setPower(0);

        if (TEST_CR_SERVO_1) testCRServo1.setPower(0);
        if (TEST_CR_SERVO_2) testCRServo2.setPower(0);

    } //ends runOpMode

} //ends class HardwareTest