package functions;

import functions.factories.FunctionPointFactory;
import functions.points.FunctionPoint;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LinkedListTabulatedFunctionTest {

    @Test
    void toStringTest() {
        var function = new LinkedListTabulatedFunction<FunctionPoint>(
                0, 2,
                new double[]{1.2, 3.8, 15.2},
                FunctionPointFactory.INSTANCE
        );

        String actual = function.toString();

        System.out.println(actual);
        assertEquals(
                "{(0.0, 1.2), (1.0, 3.8), (2.0, 15.2)}",
                actual
        );
    }
}