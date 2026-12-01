package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous(name = "first shoot auton", group = "Autonomous")
public class FirstShootAuton extends LinearOpMode {
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap);

        waitForStart();

        if (opModeIsActive()) {
            robot.revLauncher(1300);
            sleep(1000);
            robot.startWindmill();
            sleep(5000);
            robot.stopLauncher();
            robot.stopWindmill();


            DriveValues vals = new DriveValues();
            vals.FL = -3.0;
            vals.FR = -3.0;
            vals.BL = -3.0;
            vals.BR = -3.0;
            robot.encoderDrive(1000, vals);

            DriveValues vals2 = new DriveValues();
            vals2.FL =  30.0;
            vals2.FR = -30.0;
            vals2.BL = -30.0;
            vals2.BR =  30.0;

            robot.encoderDrive(1000, vals2);

            DriveValues vals3 = new DriveValues();
            vals3.FL = -65.0;
            vals3.FR = -65.0;
            vals3.BL = -65.0;
            vals3.BR = -65.0;
            robot.encoderDrive(1000, vals3);


            robot.encoderDrive(1000, vals2);

        }
    }
}
