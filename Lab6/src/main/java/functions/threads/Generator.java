package functions.threads;

import functions.basic.Log;

public class Generator extends Thread {
    private final TaskSemaphore semaphore;
    private final Task task;

    public Generator(Task task, TaskSemaphore semaphore) {
        this.semaphore = semaphore;
        this.task = task;
    }

    @Override
    public void run() {
        for (int i = 0; i < task.getTasksAmount() && !isInterrupted(); i++) {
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

            try {
                semaphore.beginWrite();
            } catch (InterruptedException e) {
                interrupt();
                return;
            }

            if (isInterrupted()) {
                return;
            }
            task.setFunction(function);
            task.setLeftBound(leftBound);
            task.setRightBound(rightBound);
            task.setStep(step);
            System.out.println("Source " + leftBound + " "
                    + rightBound + " " + step);
            semaphore.endWrite();
        }
    }

}
