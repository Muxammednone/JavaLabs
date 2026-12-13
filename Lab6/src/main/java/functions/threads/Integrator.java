package functions.threads;

import functions.Function;
import functions.Functions;

import java.util.concurrent.CancellationException;

public class Integrator extends Thread {
    private final TaskSemaphore semaphore;
    private final Task task;

    public Integrator(Task task, TaskSemaphore semaphore) {
        this.semaphore = semaphore;
        this.task = task;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < task.getTasksAmount() && !isInterrupted(); i++) {
                semaphore.beginRead();
                Function function = task.getFunction();
                double leftBound = task.getLeftBound();
                double rightBound = task.getRightBound();
                double step = task.getStep();

                double integral = Functions.integrate(function, leftBound, rightBound, step);
                System.out.println("Result " + leftBound + " "
                        + rightBound + " " + step + " " + integral);
                semaphore.endRead();
            }
        } catch (InterruptedException | CancellationException e) {
            interrupt();
        }
    }

}
