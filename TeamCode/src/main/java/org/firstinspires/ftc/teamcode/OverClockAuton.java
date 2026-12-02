package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "oc auton", group = "Autonomous")
public class OverClockAuton extends LinearOpMode {
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);

        waitForStart();

        if (opModeIsActive()) {
            sleep(15000);
            robot.revLauncher(1300);
            robot.startWindmill();
            sleep(7000);


            DriveValues vals2 = new DriveValues();
            vals2.FL = -20.0;
            vals2.FR =  20.0;
            vals2.BL =  20.0;
            vals2.BR = -20.0;

            robot.encoderDrive(1000, vals2);
        }
    }
}
