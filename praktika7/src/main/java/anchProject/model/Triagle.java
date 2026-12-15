package anchProject.model;

import anchProject.exception.InvalidTriangleException;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Objects;
import static java.lang.Math.pow;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = RightTriangle.class, name = "RIGHT"),
        @JsonSubTypes.Type(value = EquilateralTriangle.class, name = "EQUILATERAL"),
        @JsonSubTypes.Type(value = IsoscelesTriangle.class, name = "ISOSCELES"),
        @JsonSubTypes.Type(value = ScaleneTriangle.class, name = "SCALENE")
})

public abstract class Triagle implements Comparable<Triagle> {
    private double a;
    private double b;
    private double c;
    private Point vA;
    private Point vB;
    private Point vC;

    public Triagle(double a, double b, double c){

        if (a <= 0 || b <= 0 || c <= 0){
            throw new InvalidTriangleException("стороны должны быть ненулевыми");
        }

        if (a + b <= c || a + c <= b || b + c <= a){
            throw new InvalidTriangleException("такой треугольник не сущетсвует");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.vA = new Point(0, 0);
        this.vB = new Point(a, 0);
        double angle = Math.acos((a*a + c*c - b*b) / (2*a*c));
        this.vC = new Point(c * Math.cos(angle), c * Math.sin(angle));

    }

    public double getA() {return a;}
    public double getB() {return b;}
    public double getC() {return c;}
    public Point getVA() { return vA;}
    public Point getVB() { return vB;}
    public Point getVC() { return vC;}

    public void setA(double a) { this.a = a; }
    public void setB(double b) { this.b = b; }
    public void setC(double c) { this.c = c; }

    public double perimeter(){return a + b + c;}
    public double area(){
        double half_perimeter = perimeter() / 2;
        double area = pow((half_perimeter * (half_perimeter-a) * (half_perimeter - b) * (half_perimeter - c)), 0.5);
        return area;
    }

    public abstract TriangleType getType();

    public String getAreaFormula(){
        return switch (getType()){
            case RIGHT -> "S = a * b / 2";
            case EQUILATERAL -> "S = (3**0.5 / 4) * a**2";
            case ISOSCELES -> "S = (b/4) * (4a**2 - b**2)**0.5";
            case SCALENE -> "S = (p(p-a)(p-b)(p-c))**0.5";
        };
    }

    public String getProperties() {
        return switch (getType()) {
            case RIGHT -> "Есть прямой угол, выполняется теорема Пифагора";
            case EQUILATERAL -> "Все стороны равны, все углы по 60";
            case ISOSCELES -> "Две стороны равны, углы при основании равны";
            case SCALENE -> "Все стороны разные, все углы разные";
        };
    }

    public String getDescription(){
        return getType().getDisplayName() + " со сторонами a = " + a +
                ", b = " + b + ", c = " + c;
    }

    @Override
    public int compareTo(Triagle other) {
        return Double.compare(this.area(), other.area());
    }

    @Override
    public String toString() {
        return "Triangle{a=" + a + ", b=" + b + ", c=" + c +
                ", vertices=[" + vA + ", " + vB + ", " + vC + "]}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || other.getClass() != getClass()) return false;
        Triagle triagle = (Triagle) other;
        return Double.compare(a, triagle.a) == 0 &&
                Double.compare(b, triagle.b) == 0 &&
                Double.compare(c, triagle.c) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }


}

