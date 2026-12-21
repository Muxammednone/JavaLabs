package functions;

import functions.factories.FunctionPointFactory;
import functions.points.FunctionPoint;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ObjectMethodsTest {

    private ArrayTabulatedFunction<FunctionPoint> createArray() {
        return new ArrayTabulatedFunction<>(
                0, 2,
                new double[]{1.2, 3.8, 15.2},
                FunctionPointFactory.INSTANCE
        );
    }

    private LinkedListTabulatedFunction<FunctionPoint> createList() {
        return new LinkedListTabulatedFunction<>(
                0, 2,
                new double[]{1.2, 3.8, 15.2},
                FunctionPointFactory.INSTANCE
        );
    }

    @Test
    void toStringTest() {
        var array = createArray();
        var list = createList();

        System.out.println("Array: " + array);
        System.out.println("List:  " + list);

        String expected = "{(0.0, 1.2), (1.0, 3.8), (2.0, 15.2)}";

        assertEquals(expected, array.toString());
        assertEquals(expected, list.toString());
    }

    @Test
    void equalsTest() {
        var array = createArray();
        var arrayCopy = createArray();
        var list = createList();
        var listCopy = createList();

        // Равенство с собой и с объектом своего класса.
        assertEquals(array, array);
        assertEquals(list, list);
        assertEquals(array, arrayCopy);
        assertEquals(list, listCopy);

        // Равенство объектов разных классов в обе стороны.
        assertEquals(array, list);
        assertEquals(list, array);

        // Отличается одна координата.
        arrayCopy.setPointY(1, 99);
        listCopy.setPointY(1, 99);

        assertNotEquals(array, arrayCopy);
        assertNotEquals(list, listCopy);
        assertNotEquals(array, listCopy);
        assertNotEquals(listCopy, array);
        assertNotEquals(list, arrayCopy);
        assertNotEquals(arrayCopy, list);

        // Изменённые функции равны между собой.
        assertEquals(arrayCopy, listCopy);
        assertEquals(listCopy, arrayCopy);

        assertFalse(array.equals(null));
        assertFalse(list.equals(null));
        assertFalse(array.equals("function"));
        assertFalse(list.equals("function"));
    }

    @Test
    void equalsWithDifferentPointCountTest() {
        var array = createArray();
        var shorterArray = createArray();
        var list = createList();
        var shorterList = createList();

        shorterArray.deletePoint(1);
        shorterList.deletePoint(1);

        assertNotEquals(array, shorterArray);
        assertNotEquals(list, shorterList);
        assertNotEquals(array, shorterList);
        assertNotEquals(shorterList, array);
        assertNotEquals(list, shorterArray);
        assertNotEquals(shorterArray, list);
    }

    @Test
    void hashCodeTest() {
        var array = createArray();
        var arrayCopy = createArray();
        var list = createList();
        var listCopy = createList();

        System.out.println("Array:     " + array.hashCode());
        System.out.println("ArrayCopy: " + arrayCopy.hashCode());
        System.out.println("List:      " + list.hashCode());
        System.out.println("ListCopy:  " + listCopy.hashCode());

        assertEquals(array, arrayCopy);
        assertEquals(list, listCopy);
        assertEquals(array, list);

        assertEquals(array.hashCode(), arrayCopy.hashCode());
        assertEquals(list.hashCode(), listCopy.hashCode());
        assertEquals(array.hashCode(), list.hashCode());

        int oldArrayHash = array.hashCode();
        int oldListHash = list.hashCode();

        array.setPointY(1, array.getPointY(1) + 0.001);
        list.setPointY(1, list.getPointY(1) + 0.001);

        System.out.println(
                "Array после изменения: " + oldArrayHash
                        + " -> " + array.hashCode()
        );
        System.out.println(
                "List после изменения: " + oldListHash
                        + " -> " + list.hashCode()
        );

        assertNotEquals(array, arrayCopy);
        assertNotEquals(list, listCopy);
        assertNotEquals(oldArrayHash, array.hashCode());
        assertNotEquals(oldListHash, list.hashCode());

        // Одинаковые изменения сохраняют равенство и одинаковые хеши.
        assertEquals(array, list);
        assertEquals(array.hashCode(), list.hashCode());
    }

    @Test
    void hashCodeIncludesPointCount() {
        var arrayWithZeroPoint = new ArrayTabulatedFunction<>(
                -1, 1,
                new double[]{1, 0, 1},
                FunctionPointFactory.INSTANCE
        );
        var arrayWithoutZeroPoint = new ArrayTabulatedFunction<>(
                -1, 1,
                new double[]{1, 1},
                FunctionPointFactory.INSTANCE
        );
        var listWithZeroPoint = new LinkedListTabulatedFunction<>(
                -1, 1,
                new double[]{1, 0, 1},
                FunctionPointFactory.INSTANCE
        );
        var listWithoutZeroPoint = new LinkedListTabulatedFunction<>(
                -1, 1,
                new double[]{1, 1},
                FunctionPointFactory.INSTANCE
        );

        assertNotEquals(arrayWithZeroPoint, arrayWithoutZeroPoint);
        assertNotEquals(listWithZeroPoint, listWithoutZeroPoint);
        assertNotEquals(arrayWithZeroPoint.hashCode(), arrayWithoutZeroPoint.hashCode());
        assertNotEquals(listWithZeroPoint.hashCode(), listWithoutZeroPoint.hashCode());

        assertEquals(arrayWithZeroPoint, listWithZeroPoint);
        assertEquals(arrayWithZeroPoint.hashCode(), listWithZeroPoint.hashCode());
        assertEquals(arrayWithoutZeroPoint, listWithoutZeroPoint);
        assertEquals(arrayWithoutZeroPoint.hashCode(), listWithoutZeroPoint.hashCode());
    }

    @Test
    void arrayCloneTest() throws CloneNotSupportedException {
        checkDeepClone(createArray());
    }

    @Test
    void listCloneTest() throws CloneNotSupportedException {
        checkDeepClone(createList());
    }

    private void checkDeepClone(TabulatedFunction<FunctionPoint> original)
            throws CloneNotSupportedException {

        TabulatedFunction<FunctionPoint> copy = original.clone();

        assertNotSame(original, copy);
        assertEquals(original.getClass(), copy.getClass());
        assertEquals(original, copy);
        assertEquals(copy, original);
        assertEquals(original.hashCode(), copy.hashCode());

        // Изменение точки оригинала не должно затронуть копию.
        original.setPointY(0, 100);

        assertEquals(1.2, copy.getPointY(0));
        assertNotEquals(original, copy);

        // Изменение копии не должно затронуть оригинал.
        copy.setPointY(1, -100);

        assertEquals(3.8, original.getPointY(1));

        // Изменение структуры оригинала не должно затронуть копию.
        original.deletePoint(1);

        assertEquals(2, original.getPointsCount());
        assertEquals(3, copy.getPointsCount());
        assertEquals(1.0, copy.getPointX(1));
        assertEquals(2.0, copy.getPointX(2));

        System.out.println("Оригинал после изменений: " + original);
        System.out.println("Копия после изменений:   " + copy);
    }
}
