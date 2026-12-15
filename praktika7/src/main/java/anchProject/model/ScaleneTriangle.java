package anchProject.model;

import anchProject.exception.InvalidTriangleException;

public class ScaleneTriangle extends Triagle{
    public ScaleneTriangle(double a, double b, double c){
        super(a, b, c);
        if (a == b || b == c || a == c) {
            throw new InvalidTriangleException("Это не разносторонний треугольник");
        }
    }

    public ScaleneTriangle() {
        super(1, 1, 1);  // временные валидные значения, потом перезапишутся
    }

    @Override
    public TriangleType getType() {
        return TriangleType.SCALENE;
    }

    @Override
    public String getDescription() {
        return "разносторонний треугольник со сторонами a = " + getA() +
                ", b = " + getB() + ", c = " + getC();
    }
}
