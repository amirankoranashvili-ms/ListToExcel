import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReflectionHandler {

    private final Class<?> clazz;
    private final List<Field> fields;

    public ReflectionHandler(Class<?> clazz) {
        this.clazz = clazz;
        this.fields = collectFields();
    }


    private List<Field> collectFields() {
        Class<?> currClass = clazz;
        List<Field> fields = new ArrayList<>();

        while (currClass != Object.class) {
            fields.addAll(0, Arrays.asList(currClass.getDeclaredFields()));
            currClass = currClass.getSuperclass();
        }

        fields.forEach(f -> f.setAccessible(true));
        return fields;
    }
    
    @SuppressWarnings("unused")
    public List<Field> getFields() {
        return fields;
    }

    public String[] getFieldNames() {
        return fields.stream()
                .map(Field::getName)
                .toArray(String[]::new);
    }

    public String[] getObjectFieldValues(Object o) {
        if (!clazz.isInstance(o)) throw new IllegalArgumentException("Object is of wrong type.");

        String[] values = new String[fields.size()];
        for (int i = 0; i < fields.size(); i++) {
            try {
                Object value = fields.get(i).get(o);
                values[i] = (value == null) ? "null" : value.toString();
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        return values;
    }

}
