package anchProject.model;

public record Point(double x, double y) implements  Comparable<Point>{
    public Point {
        if (Double.isNaN(x) || Double.isNaN(y)){
            throw new IllegalArgumentException("координаты не могут быть NaN");
        }
    }

    public double distanceFromStart(){
        return Math.sqrt(x*x + y*y);
    }

    public double distanceTo(Point other){
        return Math.sqrt(Math.pow(other.x - x, 2) + Math.pow(other.y - y, 2));
    }

    @Override
    public int compareTo(Point other){
        return Double.compare(this.distanceFromStart(), other.distanceFromStart());
    }
}
