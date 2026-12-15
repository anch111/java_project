package anchProject.service;

import anchProject.model.Triagle;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TriangleRepository {

    private static final String FILE_NAME = "triangles.json";
    private final ObjectMapper mapper;
    private final File file;

    public TriangleRepository() {
        this.mapper = new ObjectMapper();
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        this.file = new File(FILE_NAME);
    }

    public List<Triagle> load() {
        if (!file.exists()) {
            System.out.println("Файл " + FILE_NAME + " не найден — начинаем с пустого списка.");
            return new ArrayList<>();
        }
        try {
            return mapper.readValue(file, new TypeReference<List<Triagle>>() {});
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(List<Triagle> triangles) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, triangles);
            System.out.println("Сохранено " + triangles.size() + " треугольников в " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Не удалось сохранить файл: " + e.getMessage());
        }
    }

}
