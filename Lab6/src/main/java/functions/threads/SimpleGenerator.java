package functions.threads;

import functions.Functions;
import functions.basic.Log;

public class SimpleGenerator implements Runnable{
    private final Task task;

    public SimpleGenerator(Task task) {
        this.task = task;
    }

    @Override
    public void run() {
        for (int i = 0; i < task.getTasksAmount(); i++) {
            double base;
            do {
                base = 1 + Math.random() * 9;
            } while (base <= 1);

            Log function = new Log(base);

            double leftBound;
            do {
                leftBound = Math.random() * 100;
            } while (leftBound == 0);

            double rightBound = 100 + Math.random() * 100;

            double step;
            do {
                step = Math.random();
            } while (step == 0);

            synchronized (task) {
                task.setFunction(function);
                task.setLeftBound(leftBound);
                task.setRightBound(rightBound);
                task.setStep(step);
            }

            System.out.println("Source " + leftBound + " "
                    + rightBound + " " + step);
        }
    }
}

