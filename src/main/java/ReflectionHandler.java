import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import entities.Employee;
import entities.Manager;
import entities.Person;

public class ReflectionHandler {

//    private static List<Field> FIELDS;

    public static void main(String[] args) {
        Person person = new Person("nick", "holden", 37, 1.84);
        Person employee = new Employee("another", "asap", 23, 1.78, 500, "IT");
        Person manager = new Manager("as", "s", 23, 1.33, 3455, "YES", 23, false);

        System.out.println(Arrays.toString(getClassFieldNames(person.getClass())));
        System.out.println(Arrays.toString(getObjectFieldValues(person)));

        System.out.println(Arrays.toString(getClassFieldNames(employee.getClass())));
        System.out.println(Arrays.toString(getObjectFieldValues(employee)));

        System.out.println(Arrays.toString(getClassFieldNames(manager.getClass())));
        System.out.println(Arrays.toString(getObjectFieldValues(manager)));

    }

    public static List<Field> getClassFields(Class<?> clazz) {
//        if (FIELDS != null) {
//            return FIELDS;
//        }

        List<Field> fields = new ArrayList<>();
        String className = clazz.getName();

        while (!"java.lang.Object".equals(className)) {
            fields.addAll(0, Arrays.stream(clazz.getDeclaredFields()).toList());

            clazz = clazz.getSuperclass();
            className = clazz.getName();
        }

        fields.forEach(f -> f.setAccessible(true));

//        FIELDS = fields;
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
