package functions;

import functions.points.FunctionPoint;
import functions.points.FunctionPointString;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class FunctionPointObjectMethodsTest {

    @Test
    void toStringContainsBothCoordinates() {
        assertEquals("(1.1, -7.5)", new FunctionPoint(1.1, -7.5).toString());
    }

    @Test
    void equalsUsesBothCoordinates() {
        FunctionPoint point = new FunctionPoint(1.1, -7.5);
        FunctionPoint equalPoint = new FunctionPoint(1.1, -7.5);

        assertEquals(point, point);
        assertEquals(point, equalPoint);
        assertEquals(equalPoint, point);
        assertNotEquals(point, new FunctionPoint(1.2, -7.5));
        assertNotEquals(point, new FunctionPoint(1.1, -7.4));
        assertFalse(point.equals(null));
        assertFalse(point.equals("(1.1, -7.5)"));
    }

    @Test
    void equalsIsSymmetricForBasePointAndSubclass() {
        FunctionPoint point = new FunctionPoint(1.1, -7.5);
        FunctionPointString pointWithString = new FunctionPointString(1.1, -7.5, "data");

        assertNotEquals(point, pointWithString);
        assertNotEquals(pointWithString, point);
    }

    @Test
    void functionPointStringEqualsUsesCoordinatesAndString() {
        FunctionPointString point = new FunctionPointString(1.1, -7.5, "data");
        FunctionPointString equalPoint = new FunctionPointString(1.1, -7.5, "data");

        assertEquals(point, equalPoint);
        assertEquals(equalPoint, point);
        assertEquals(point.hashCode(), equalPoint.hashCode());
        assertNotEquals(point, new FunctionPointString(1.2, -7.5, "data"));
        assertNotEquals(point, new FunctionPointString(1.1, -7.4, "data"));
        assertNotEquals(point, new FunctionPointString(1.1, -7.5, "other"));

        point.setS(null);
        equalPoint.setS(null);
        assertEquals(point, equalPoint);
        assertEquals(point.hashCode(), equalPoint.hashCode());
    }

    @Test
    void equalPointsHaveEqualHashCodes() {
        FunctionPoint point = new FunctionPoint(1.1, -7.5);
        FunctionPoint equalPoint = new FunctionPoint(1.1, -7.5);

        assertEquals(point.hashCode(), equalPoint.hashCode());
        assertNotEquals(point.hashCode(), new FunctionPoint(1.101, -7.5).hashCode());
        assertNotEquals(point.hashCode(), new FunctionPoint(1.1, -7.499).hashCode());
    }

    @Test
    void cloneCreatesIndependentPoint() throws CloneNotSupportedException {
        FunctionPoint original = new FunctionPoint(1.1, -7.5);
        FunctionPoint copy = original.clone();

        assertNotSame(original, copy);
        assertEquals(original, copy);
        assertEquals(original.hashCode(), copy.hashCode());

        original.setX(10.0);
        original.setY(20.0);

        assertEquals(1.1, copy.getX());
        assertEquals(-7.5, copy.getY());
        assertNotEquals(original, copy);
    }
}
