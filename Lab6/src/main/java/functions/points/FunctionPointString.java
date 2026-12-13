package functions.points;

import functions.points.FunctionPoint;

import java.io.Serial;
import java.util.Objects;

public class FunctionPointString extends FunctionPoint {
    @Serial
    private final static long serialVersionUID = 1L;
    
    private String s;

    public String getS() {
        return s;
    }

    public void setS(String s) {
        this.s = s;
    }

    public FunctionPointString(double x, double y, String s) {
        super(x, y);
        this.s = s;
    }

    public FunctionPointString(FunctionPointString point) {
        super(point.getX(), point.getY());
        this.s = point.s;
    }

    public FunctionPointString(){
        super(0, 0);
        s = "no data";
    }

    @Override
    public String toString() {
        return s;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FunctionPointString point)) return false;
        return point.getX() == this.getX() && point.getY() == this.getX() && this.getS().equals(point.getS());
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + (s == null ? 0 : s.hashCode());
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
