package functions.points;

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
        return "(" + getX() + ", " + getY() + ")" + " " + s;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || obj.getClass() != getClass()) return false;
        var point = (FunctionPointString) obj;
        return point.getX() == getX()
                && point.getY() == getY()
                && Objects.equals(point.getS(), getS());
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + (s == null ? 0 : s.hashCode());
    }

    @Override
    public FunctionPointString clone() throws CloneNotSupportedException {
        return (FunctionPointString) super.clone();
    }
}
