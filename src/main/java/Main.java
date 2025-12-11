import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {

    public static final String DIR_PATH = "src/main/resources/";
    public static final int DATA_COUNT = 1_000_000;
    public static final int BATCH_SIZE = 50_000;

    public static void main(String[] args) {
        Instant start = Instant.now();

        log("Process started");
        log("Reading data");
        List<Object> data = DataProvider.provideManagers(DATA_COUNT);
        log("Dara read successfully");
        writeData(data, "output.xlsx");

        Instant end = Instant.now();
        long duration = Duration.between(start, end).toMillis();
        log("Process ended. Rows Written: " + (data.size() + 1) + ". Total Duration: " + duration + "ms");
    }

    public static void writeData(List<Object> data, String filename) {
        Class<?> clazz = data.getFirst().getClass();
        String className = clazz.getName();

        ReflectionHandler handler = new ReflectionHandler(clazz);
        try (ExcelWriter writer = new ExcelWriter()) {
            writer.addSheet(className + " sheet");
            log("Sheet added");
            writer.writeRow(handler.getFieldNames());
            log("Field names written");

            int batchNumber = 1;
            for (int i = 0; i < data.size(); i += BATCH_SIZE) {
                int end = Math.min(i + BATCH_SIZE, data.size());
                List<Object> batchData = data.subList(i, end);

                batchData.parallelStream()
                        .map(handler::getObjectFieldValues)
                        .sequential()
                        .forEach(writer::writeRow);

                log("Batch #" + batchNumber++ + " written");
            }

            log("Data written");
            log("Saving file..");
            writer.save(DIR_PATH + filename);
            log("File saved");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void log(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss SSS"));
        System.out.println("[" + timestamp + "] " + message + ".");
    }

}
