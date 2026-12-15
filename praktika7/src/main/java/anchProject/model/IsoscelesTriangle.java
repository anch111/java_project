package anchProject.model;

import anchProject.exception.InvalidTriangleException;

import java.util.Objects;

public class IsoscelesTriangle extends Triagle {
    private double equalSides;
    private double base;

    public IsoscelesTriangle(double equalSides, double base){
        super(equalSides, equalSides, base);
        if (equalSides <= 0 || base <= 0) {
            throw new InvalidTriangleException("Стороны должны быть > 0");
        }
        this.equalSides = equalSides;
        this.base = base;
    }

    public IsoscelesTriangle() {
        super(1, 1, 1);  // временные валидные значения, потом перезапишутся
    }

    public double getEqualSides() { return equalSides; }
    public double getBase() { return base; }
    public void setEqualSides(double equalSides) { this.equalSides = equalSides; }
    public void setBase(double base) { this.base = base; }

    @Override
    public TriangleType getType() {
        return TriangleType.ISOSCELES;
    }

    @Override
    public double area() {
        return (base / 4) * Math.sqrt(4 * equalSides * equalSides - base * base);
    }

    @Override
    public String getDescription() {
        return "равнобедренный треугольник: боковая сторона " + equalSides + ", основание " + base;
    }

    @Override
    public String toString() {
        return super.toString() + ", IsoscelesTriangle{equalSide=" + equalSides + ", base=" + base + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        IsoscelesTriangle that = (IsoscelesTriangle) o;
        return Double.compare(that.equalSides, equalSides) == 0 &&
                Double.compare(that.base, base) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), equalSides, base);
    }

}
