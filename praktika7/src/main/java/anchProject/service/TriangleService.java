package anchProject.service;

import anchProject.exception.InvalidTriangleException;
import anchProject.exception.TriangleNotFound;
import anchProject.model.*;
import java.util.ArrayList;
import java.util.List;

public class TriangleService {
    private final List<Triagle> triangles = new ArrayList<>();
    private final TriangleRepository repository;

    public TriangleService(TriangleRepository repository) {
        this.repository = repository;
        this.triangles.addAll(repository.load());
    }

    public void addTriangle(Triagle triangle) {
        triangles.add(triangle);
        repository.save(triangles);
    }

    public Triagle getByIndex(int index) throws TriangleNotFound {
        if (index < 0 || index >= triangles.size()) {
            throw new TriangleNotFound(index, triangles.size());
        }
        return triangles.get(index);
    }

    public List<Triagle> getAll() {
        return triangles;
    }

    public void sortByArea() {
        triangles.sort(null);
        repository.save(triangles);
    }

    public double averageArea() {
        if (triangles.isEmpty()) {
            throw new ArithmeticException("Список пуст");
        }
        double sum = 0;
        for (Triagle t : triangles) sum += t.area();
        return sum / triangles.size();
    }

    public int size() {
        return triangles.size();
    }

    public boolean isEmpty() {
        return triangles.isEmpty();
    }
}
