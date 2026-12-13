import functions.Function;
import functions.Functions;
import functions.TabulatedFunction;
import functions.TabulatedFunctions;
import functions.basic.Exp;
import functions.basic.Log;
import functions.threads.*;

public class Main {
    public static void main(String[] args) {
        complicatedThreads();
    }

    public static void complicatedThreads(){
        Task task = new Task(1000);
        TaskSemaphore semaphore = new TaskSemaphore();

        Generator generator = new Generator(task, semaphore);
        Integrator integrator = new Integrator(task, semaphore);
        generator.setPriority(Thread.MAX_PRIORITY);
        integrator.setPriority(Thread.MIN_PRIORITY);

        generator.start();
        integrator.start();
        try {
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            generator.interrupt();
            integrator.interrupt();
        }
    }

    public static void simpleThreads(){
        Task task = new Task(1000);
        task.setFunction(new Log(2));
        task.setLeftBound(1);
        task.setRightBound(100);
        task.setStep(0.1);

        Thread generator = new Thread(new SimpleGenerator(task));
        Thread integrator = new Thread(new SimpleIntegrator(task));

        generator.setPriority(1);
        integrator.setPriority(1);


        integrator.start();
        generator.start();
    }

    public static void nonThread() {
        Task task = new Task(100);

        for (int i = 0; i < task.getTasksAmount(); i++) {
            double base;
            do {
                base = 1 + Math.random() * 9;
            } while (base <= 1);
            task.setFunction(new Log(base));

            double leftBound;
            do {
                leftBound = Math.random() * 100;
            } while (leftBound == 0);
            task.setLeftBound(leftBound);
            task.setRightBound(100 + Math.random() * 100);

            double step;
            do {
                step = Math.random();
            } while (step == 0);
            task.setStep(step);

            System.out.println("Source " + task.getLeftBound() + " "
                    + task.getRightBound() + " " + task.getStep());

            double integral = Functions.integrate(task.getFunction(),
                    task.getLeftBound(), task.getRightBound(), task.getStep());

            System.out.println("Result " + task.getLeftBound() + " "
                    + task.getRightBound() + " " + task.getStep() + " " + integral);
        }
    }
}
