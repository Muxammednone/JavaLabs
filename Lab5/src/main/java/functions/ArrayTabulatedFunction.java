package functions;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.Objects;

import functions.TabulatedFunction;
import functions.exceptions.FunctionPointIndexOutOfBoundsException;
import functions.exceptions.InappropriateFunctionPointException;
import functions.factories.PointFactory;
import functions.points.FunctionPoint;

public class ArrayTabulatedFunction<T extends FunctionPoint> implements TabulatedFunction<T>, Serializable{
    @Serial
    private final static long serialVersionUID = 1L;
    private T[] points;
    private int len;
    private int capacity;

    private final PointFactory<T> factory;

    public int getCapacity(){
        return capacity;
    }

    public ArrayTabulatedFunction(double leftX, double rightX, int pointsCount, PointFactory<T> factory){
        this(leftX, rightX, new double[pointsCount], factory);
    }

    public ArrayTabulatedFunction(double leftX, double rightX, double[] values, PointFactory<T> factory){
        int n = values.length;
        if (rightX <= leftX || n < 2) throw new IllegalArgumentException();

        this.factory = factory;
        double step = (rightX - leftX) / (n - 1);

        this.len = n;
        this.capacity = n * 2;
        T[] points = factory.createArray(capacity);

        for (int i = 0; i < n; i++){
            double x = leftX + step * i;
            points[i] = factory.create(x, values[i]);
        }

        this.points = points;
    }

    public ArrayTabulatedFunction(T[] points, PointFactory<T> factory){
        int n = points.length;
        if (n < 2) throw new IllegalArgumentException("len less than 2");

        for (int i = 1; i < n; i++){
            if (points[i].getX() <= points[i - 1].getX()) throw new IllegalArgumentException("points not sorted by x");
        }
        
        this.factory = factory;
        this.points = factory.createArray(n * 2);
        for (int i = 0; i < n; i++){
            this.points[i] = factory.copy(points[i]);
        }

        this.len = n;
        this.capacity = n * 2;
    }


    @Override
    public double getLeftDomainBorder(){
        return points[0].getX();
    }

    @Override
    public double getRightDomainBorder(){
        return points[len - 1].getX();
    }

    @Override
    public double getFunctionValue(double x){
        if (x < getLeftDomainBorder() || x > getRightDomainBorder()) return Double.NaN;

        int di = 0;
        while (x > points[di + 1].getX()){
            di++;
        }

        FunctionPoint leftPoint = points[di];
        FunctionPoint rightPoint = points[di + 1];

        return (x - leftPoint.getX()) * (rightPoint.getY() - leftPoint.getY()) / (rightPoint.getX() - leftPoint.getX()) + leftPoint.getY();
    }


    @Override
    public int getPointsCount(){
        return len;
    }

    @Override
    public T getPoint(int index){
        if (index < 0 || index >= len) throw new FunctionPointIndexOutOfBoundsException("function point index out of bounds");
        // Инкапсуляцию поправил, getPoint возвращает копию 
        // чтобы мы не могли изменить эту точку в массиве
        // для этого у меня есть сеттеры
        return this.factory.copy(points[index]);
    }

    @Override
    public void setPoint(int index, T point)
        throws InappropriateFunctionPointException{
            if (index < 0 || index >= len) throw new FunctionPointIndexOutOfBoundsException("function point index out of bounds");
            // улучшил проверку интервала
            if (
                (index > 0 && point.getX() <= getPointX(index - 1)) || 
                (index < len - 1 && point.getX() >= getPointX(index  + 1))
            ) throw new InappropriateFunctionPointException("inappropriate exception");

            points[index] = this.factory.copy(point);
    }   

    @Override
    public double getPointX(int index){
        if (index < 0 || index >= len) throw new FunctionPointIndexOutOfBoundsException("function point index out of bounds");
        return points[index].getX();
    }

    @Override
    public void setPointX(int index, double x)
        throws InappropriateFunctionPointException{
            if (index < 0 || index >= len) throw new FunctionPointIndexOutOfBoundsException("function point index out of bounds");
            if (
                (index > 0 && x <= getPointX(index - 1)) || 
                (index < len - 1 && x >= getPointX(index  + 1))
            ) throw new InappropriateFunctionPointException("inappropriate exception");

            points[index].setX(x);
    }

    @Override
    public double getPointY(int index){
        if (index < 0 || index >= len) throw new FunctionPointIndexOutOfBoundsException("function point index out of bounds");
        return points[index].getY();
    }

    @Override
    public void setPointY(int index, double y){
        if (index < 0 || index >= len) throw new FunctionPointIndexOutOfBoundsException("function point index out of bounds");
        points[index].setY(y);
    }

    @Override
    public void deletePoint(int index){
        if (len < 3) throw new IllegalStateException("removing from array thats en less than 3");
        if (index < 0 || index >= len) throw new FunctionPointIndexOutOfBoundsException("function point index out of bounds");
        for (int i = index; i < len - 1; i++){
            points[i] = points[i + 1];
        }
        points[len - 1] = null;
        len--;
    }

    @Override
    public void addPoint(T point)
        throws InappropriateFunctionPointException{
        // нахождение интервала и проверка на равенство точек
        // потом проверка на выделение памяти
        // сдвиг елементов

        int di = 0;
        while (di != len && point.getX()  > getPointX(di)){
            di++;
        }

        if (di < len && point.getX() == getPointX(di)) {
            throw new InappropriateFunctionPointException("inappropriate exception"); 
        }


        if (len == capacity){
            T[] newPoints = this.factory.createArray(capacity * 2);
            System.arraycopy(points, 0, newPoints, 0, len);
            this.points = newPoints;
            capacity = capacity * 2;
        }

        
        for (int i = len; i > di; i--){
            points[i] = points[i - 1];
        }
        points[di] = this.factory.copy(point);
        len++;
    }


    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("{");
        for (int i = 0; i< getPointsCount() - 1; i++){
            result.append(points[i].toString()).append(", ");
        }
        result.append(points[getPointsCount() - 1].toString()).append("}");
        return result.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj instanceof ArrayTabulatedFunction<? extends FunctionPoint> array){
            if (getPointsCount() != array.getPointsCount()) return false;
            for (int i = 0; i < getPointsCount(); i++){
                if (!points[i].equals(array.points[i])) return false;
            }
        }
        else if (obj instanceof TabulatedFunction<? extends FunctionPoint> func){
            if (getPointsCount() != func.getPointsCount()) return false;
            for (int i = 0; i < getPointsCount(); i++){
                if (!points[i].equals(func.getPoint(i))) return false;
            }
        }
        else return false;

        return true;
    }

    @Override
    public int hashCode() {
        int result = len;
        for (int i = 0; i < len; i++) {
            result = 31 * result + points[i].hashCode();
        }
        return result;
    }

    @Override
    @SuppressWarnings("unchecked")
    public ArrayTabulatedFunction<T> clone() throws CloneNotSupportedException {
        ArrayTabulatedFunction<T> copy = (ArrayTabulatedFunction<T>) super.clone();

        copy.points = factory.createArray(capacity);

        for (int i = 0; i < len; i++) {
            copy.points[i] = (T) points[i].clone();
        }

        return copy;
    }
}
