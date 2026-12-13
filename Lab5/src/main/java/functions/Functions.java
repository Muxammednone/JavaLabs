package functions;

import functions.Function;
import functions.meta.*;


public class Functions {
    private Functions(){}

    public static functions.Function shift(functions.Function f, double shiftX, double shiftY){
        return new Shift(f, shiftX, shiftY);
    }

    public static functions.Function scale(functions.Function f, double scaleX, double scaleY){
        return new Scale(f, scaleX, scaleY);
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
