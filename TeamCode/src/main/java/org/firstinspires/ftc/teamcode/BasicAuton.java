package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "Basic Timed Auto", group = "Autonomous")
public class BasicAuton extends LinearOpMode {
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);

        waitForStart();

        if (opModeIsActive()) {
            DriveValues vals = new DriveValues();
            vals.FL = 10.0;
            vals.FR = 10.0;
            vals.BL = 10.0;
            vals.BR = 10.0;

            robot.encoderDrive(1000, vals);
        }
    }
}
