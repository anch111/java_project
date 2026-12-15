package anchProject.model;

public enum TriangleType {
    RIGHT("прямоугольный", "a * b / 2"),
    EQUILATERAL("равносторонний", "(3**0.5 / 4) * a**2"),
    ISOSCELES("равнобедренный", "(b/4 * (4a**2 - b**2)**0.5"),
    SCALENE("разносторонний", "формула Герона");

    private final String displayName;
    private final String areaFormula;

    TriangleType(String displayName, String areaFormula){
        this.displayName = displayName;
        this.areaFormula = areaFormula;
    }

    public String getDisplayName() {return displayName;}
    public String getAreaFormula() {return areaFormula;}

}
