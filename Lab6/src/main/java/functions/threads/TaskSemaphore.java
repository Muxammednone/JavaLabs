package functions.threads;

// One generator and one integrator share a single task.
public class TaskSemaphore {
    private boolean full;

    public synchronized void beginWrite() throws InterruptedException {
        while (full) {
            wait();
        }
    }

    public synchronized void endWrite() {
        full = true;
        notifyAll();
    }

    public synchronized void beginRead() throws InterruptedException {
        while (!full) {
            wait();
        }
    }

    public synchronized void endRead() {
        full = false;
        notifyAll();
    }
}
