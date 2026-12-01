package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Robot {
    RobotHardware hardware;

    public Robot(HardwareMap hw) {
       hardware = new RobotHardware(hw);
    }

    public void runDriveTrain(DriveValues vals) {
        hardware.leftDriveFront.setPower(vals.FL);
        hardware.rightDriveFront.setPower(vals.FR);
        hardware.leftDriveBack.setPower(vals.BL);
        hardware.rightDriveBack.setPower(vals.BR);
    }

    public void endDriveTrain() {
        hardware.leftDriveFront.setPower(0);
        hardware.rightDriveFront.setPower(0);
        hardware.leftDriveBack.setPower(0);
        hardware.rightDriveBack.setPower(0);
    }

    public void runIntake() {
       hardware.intake.setPower(1);
       hardware.rightIntakeServo.setPower(-1);
       hardware.leftIntakeServo.setPower(-1);
    }

    public void stopIntake() {
       hardware.intake.setPower(0);
       hardware.rightIntakeServo.setPower(0);
       hardware.leftIntakeServo.setPower(0);
    }

    public void revLauncher(double velocity) {
       hardware.launcher.setVelocity(velocity);
    }

    public void startWindmill() {
        hardware.windmillServo.setPower(-1.0);
    }

    public void stopWindmill() {
        hardware.windmillServo.setPower(0.0);
    }

    public void stopLauncher() {
       hardware.launcher.setVelocity(0);
       hardware.windmillServo.setPower(0.0);
    }

    public double getLauncherVelocity() {
       return hardware.launcher.getVelocity();
    }

    public double getRotationDegrees() {
       return hardware.imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }

    public void setFlowerIntake() {
        hardware.flowerIntake.setPosition(0.5);
    }

    public void endFlowerIntake() {
        hardware.flowerIntake.setPosition(1);
    }

    public void encoderDrive(double speed, DriveValues dv) {
       double flInches = dv.FL;
       double blInches = dv.BL;
       double frInches = dv.FR;
       double brInches = dv.BR;

       int newFlTarget, newBlTarget, newFrTarget, newBrTarget;

       newFlTarget = hardware.leftDriveFront.getCurrentPosition() + (int)(flInches * hardware.COUNTS_PER_INCH);
       newBlTarget = hardware.leftDriveBack.getCurrentPosition() + (int)(blInches * hardware.COUNTS_PER_INCH);
       newFrTarget = hardware.rightDriveFront.getCurrentPosition() + (int)(frInches * hardware.COUNTS_PER_INCH);
       newBrTarget = hardware.rightDriveBack.getCurrentPosition() + (int)(brInches * hardware.COUNTS_PER_INCH);

       hardware.leftDriveFront.setTargetPosition(newFlTarget);
       hardware.leftDriveBack.setTargetPosition(newBlTarget);
       hardware.rightDriveFront.setTargetPosition(newFrTarget);
       hardware.rightDriveBack.setTargetPosition(newBrTarget);

       hardware.leftDriveFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
       hardware.leftDriveBack.setMode(DcMotor.RunMode.RUN_TO_POSITION);
       hardware.rightDriveFront.setMode(DcMotor.RunMode.RUN_TO_POSITION);
       hardware.rightDriveBack.setMode(DcMotor.RunMode.RUN_TO_POSITION);

       hardware.leftDriveFront.setPower(Math.abs(speed));
       hardware.leftDriveBack.setPower(Math.abs(speed));
       hardware.rightDriveFront.setPower(Math.abs(speed));
       hardware.rightDriveBack.setPower(Math.abs(speed));

        while ((hardware.leftDriveFront.isBusy() && hardware.leftDriveBack.isBusy() && hardware.rightDriveFront.isBusy() && hardware.rightDriveBack.isBusy())) {
            // telemetry.addData("Target", "FL:%d FR:%d", newFlTarget, newFrTarget);
            // telemetry.addData("Actual", "FL:%d FR:%d", haredware.leftDriveFront.getCurrentPosition(), hardware.rightDriveFront.getCurrentPosition());
            // telemetry.update();
        }

       hardware.leftDriveFront.setPower(0);
       hardware.leftDriveBack.setPower(0);
       hardware.rightDriveFront.setPower(0);
       hardware.rightDriveBack.setPower(0);

       hardware.leftDriveFront.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       hardware.leftDriveBack.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       hardware.rightDriveFront.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
       hardware.rightDriveBack.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void setTargetRotation(Integer i) {}
}
