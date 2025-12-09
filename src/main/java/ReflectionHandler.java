import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReflectionHandler {

    public static List<Field> getClassFields(Class<?> clazz) {

        List<Field> fields = new ArrayList<>();
        String className = clazz.getName();

        while (!"java.lang.Object".equals(className)) {
            fields.addAll(0, Arrays.stream(clazz.getDeclaredFields()).toList());

            clazz = clazz.getSuperclass();
            className = clazz.getName();
        }

        fields.forEach(f -> f.setAccessible(true));

        return fields;
    }

    public static String[] getClassFieldNames(Class<?> clazz) {
        return getClassFields(clazz).stream()
                .map(Field::getName)
                .toArray(String[]::new);
    }

    public static String[] getObjectFieldValues(Object o) {
        Field[] fields = getClassFields(o.getClass()).toArray(new Field[0]);
        String[] values = new String[fields.length];

        for (int i = 0; i < fields.length; i++) {
            try {
                values[i] = fields[i].get(o).toString();
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        return values;
    }

}
