package functions.points;

import java.io.Serial;
import java.io.Serializable;

public class FunctionPoint implements Serializable, Cloneable{
    @Serial
    private final static long serialVersionUID = 1L;
    
    private double x, y;

    public double getX(){
        return this.x;
    }

    public void setX(double value){
        this.x = value;
    }

    public double getY(){
        return this.y;
    }

    public void setY(double value){
        this.y = value;
    }

    public FunctionPoint(double x, double y){
        this.x = x;
        this.y = y;
    }

    public FunctionPoint(FunctionPoint point){
        this.x = point.x;
        this.y = point.y;
    }

    public FunctionPoint(){
        this.x = 0;
        this.y = 0;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || obj.getClass() != getClass()) return false;
        var point = (FunctionPoint) obj;
        return point.x == this.x && point.y == this.y;
    }

    @Override
    public int hashCode() {
        long xBits = Double.doubleToLongBits(x == 0.0 ? 0.0 : x);
        long yBits = Double.doubleToLongBits(y == 0.0 ? 0.0 : y);

        int xLow = (int) (xBits & 0xFFFFFFFFL);
        int xHigh = (int) (xBits >>> 32);

        int yLow = (int) (yBits & 0xFFFFFFFFL);
        int yHigh = (int) (yBits >>> 32);

        return 31 * (xLow ^ xHigh) + yLow ^ yHigh;
    }

    @Override
    public FunctionPoint clone() throws CloneNotSupportedException {
        return (FunctionPoint) super.clone();
    }
}
