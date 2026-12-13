package functions.threads;

import functions.Function;
import functions.Functions;

public class SimpleIntegrator implements Runnable{
    private final Task task;

    public SimpleIntegrator(Task task) {
        this.task = task;
    }


    @Override
    public void run() {
        for (int i = 0; i < task.getTasksAmount(); i++) {
            Function function;
            double leftBound;
            double rightBound;
            double step;

            synchronized (task) {
                function = task.getFunction();
                leftBound = task.getLeftBound();
                rightBound = task.getRightBound();
                step = task.getStep();
            }

            double integral = Functions.integrate(
                    function, leftBound, rightBound, step);

            System.out.println("Result " + leftBound + " "
                    + rightBound + " " + step + " " + integral);
        }
    }
}
