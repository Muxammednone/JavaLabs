package functions;

import functions.Function;
import functions.meta.*;
import java.util.concurrent.CancellationException;


public class Functions {
    private Functions(){}

    public static functions.Function shift(functions.Function f, double shiftX, double shiftY){
        return new Shift(f, shiftX, shiftY);
    }

    public static functions.Function scale(functions.Function f, double scaleX, double scaleY){
        return new Scale(f, scaleX, scaleY);
    }

    public static double integrate(Function function, double leftBound, double rightBound, double step){
        if (rightBound < leftBound || function.getLeftDomainBorder() > leftBound || function.getRightDomainBorder() < rightBound) throw new IllegalArgumentException("illegal arguments");
        if (!Double.isFinite(step) || step <= 0) {
            throw new IllegalArgumentException("step must be positive and finite");
        }
        int stepsAmount = (int) Math.floor((rightBound - leftBound) / step);
        double sum = 0;
        for (int i = 1; i <= stepsAmount; i++) {
            if (Thread.currentThread().isInterrupted()) {
                throw new CancellationException();
            }
            double leftX = leftBound + step * (i - 1);
            double rightX = leftBound + step * i;
            sum += (function.getFunctionValue(rightX) + function.getFunctionValue(leftX)) / 2 * (rightX - leftX);
        }
        double leftX = leftBound + stepsAmount * step;
        if (leftX < rightBound) {
            sum += (function.getFunctionValue(leftX)
                    + function.getFunctionValue(rightBound))
                    / 2.0 * (rightBound - leftX);
        }

        return sum;
    }

    public static functions.Function power(functions.Function f, double power){
        return new Power(f, power);
    }

    public static functions.Function sum(functions.Function f1, functions.Function f2){
        return new Sum(f1, f2);
    }

    public static functions.Function mult(functions.Function f1, functions.Function f2){
        return new Mult(f1, f2);
    }

    public static functions.Function composition(functions.Function f1, Function f2){
        return new Composition(f1, f2);
    }
}
