package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.Subsystem;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.InputHandler;
import org.firstinspires.ftc.teamcode.InputAction;

public class FlowerIntake implements Subsystem {
    public String getName() {
        return "Flower Intake System";
    }

    boolean isToggled;

    public void init(Telemetry telemetry, Robot robot, InputHandler iHandler) {
        robot.setFlowerIntake();

        telemetry.addLine("Initalizing flower subsystem...");
        iHandler.registerAction("Toggle flower", new InputAction(
                        InputHandler.Button.A,
                        InputHandler.GamepadNum.ONE,
                        InputAction.InputType.WAS_PRESSED
                    ));
 
    }

    public void update(Telemetry telemetry, Robot robot, InputHandler iHandler) {
        if (iHandler.actionHappened("Toggle flower")) {
            if (isToggled) {
                robot.endFlowerIntake();
            } else {
                robot.setFlowerIntake();
            }

            isToggled = !isToggled;
        }
    }

    public void terminate(Telemetry telemetry, Robot robot, InputHandler iHandler) {
        robot.endFlowerIntake();
        telemetry.addLine("Terminating flower system...");
    }
}
