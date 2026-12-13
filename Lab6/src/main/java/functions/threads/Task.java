package functions.threads;

import functions.Function;

public class Task {
    private Function function;
    private double leftBound;
    private double rightBound;
    private double step;
    private int tasksAmount;

    public Task(Function function, double leftBound, double rightBound, double step, int tasksAmount) {
        this.function = function;
        this.leftBound = leftBound;
        this.rightBound = rightBound;
        this.step = step;
        this.tasksAmount = tasksAmount;
    }

    public Task(int tasksAmount) {
        this.tasksAmount = tasksAmount;
    }


    public Function getFunction() {
        return function;
    }

    public double getLeftBound() {
        return leftBound;
    }

    public double getRightBound() {
        return rightBound;
    }

    public double getStep() {
        return step;
    }

    public int getTasksAmount() {
        return tasksAmount;
    }

    public void setFunction(Function function) {
        this.function = function;
    }

    public void setLeftBound(double leftBound) {
        this.leftBound = leftBound;
    }

    public void setRightBound(double rightBound) {
        this.rightBound = rightBound;
    }

    public void setStep(double step) {
        this.step = step;
    }

    public void setTasksAmount(int tasksAmount) {
        this.tasksAmount = tasksAmount;
    }
}
