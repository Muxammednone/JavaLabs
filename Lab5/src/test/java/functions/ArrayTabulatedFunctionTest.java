package functions;

import functions.factories.FunctionPointFactory;
import functions.factories.FunctionPointStringFactory;
import functions.points.FunctionPoint;
import functions.points.FunctionPointString;
import org.junit.jupiter.api.Test;

public class ArrayTabulatedFunctionTest {

    @Test
    void printTest(){
        var tabFunc1 = new ArrayTabulatedFunction<FunctionPointString>(0, 10, 11, FunctionPointStringFactory.INSTANCE);
        System.out.println(tabFunc1);
    }
}
