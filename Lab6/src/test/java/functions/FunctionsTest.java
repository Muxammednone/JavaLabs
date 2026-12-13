package functions;

import functions.basic.Exp;
import org.junit.jupiter.api.Test;

public class FunctionsTest {

    @Test
    void integrateTest(){
        Function exp = new Exp();
        double integral = Functions.integrate(exp, 0, 1, 0.001);
        System.out.println(integral);
        double teoreticIntegral = exp.getFunctionValue(1) - exp.getFunctionValue(0);
        System.out.println(teoreticIntegral);
        if (Math.abs(integral - teoreticIntegral) < 1e-6){
            System.out.println("all right");
        }
    }
}
