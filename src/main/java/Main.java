import java.io.IOException;
import java.util.List;

public class Main {

    public static final String DIR_PATH = "src/main/resources/";

    public static void main(String[] args) {
        List<Object> data = DataProvider.provideManagers();
        writeData(data, "output.xlsx");
    }

    public static void writeData(List<Object> data, String filename) {
        Class<?> clazz = data.getFirst().getClass();
        String className = clazz.getName();

        ReflectionHandler handler = new ReflectionHandler(clazz);
        try (ExcelWriter writer = new ExcelWriter()) {
            writer.addSheet(className + " sheet");
            writer.writeRow(handler.getFieldNames());

            data.stream()
                    .map(handler::getObjectFieldValues)
                    .forEach(writer::writeRow);

            writer.save(DIR_PATH + filename);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
