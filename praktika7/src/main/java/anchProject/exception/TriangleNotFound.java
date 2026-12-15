package anchProject.exception;

public class TriangleNotFound extends Exception {
    public TriangleNotFound(int index, int size) {
        super("Треугольинк с индексом" + index + "не найден." +
                "В списвке всего" + size + "треугольников. Введите индекс 0.." + (size - 1) + ".");
    }
}
