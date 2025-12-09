import entities.Employee;
import entities.Manager;
import entities.Person;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static final String DIR_PATH = "src/main/resources/";
    public static String CLASS_NAME;

    public static final List personList = List.of(
            new Person("Alice", "Smith", 30, 1.65),
            new Person("Bob", "Johnson", 45, 1.82),
            new Person("Charlie", "Williams", 22, 1.75),
            new Person("Diana", "Brown", 58, 1.60),
            new Person("Ethan", "Jones", 35, 1.90),
            new Person("Fiona", "Garcia", 28, 1.70),
            new Person("George", "Miller", 50, 1.78),
            new Person("Hannah", "Davis", 19, 1.68),
            new Person("Ivan", "Rodriguez", 41, 1.85),
            new Person("Jasmine", "Martinez", 33, 1.72),
            new Person("Kevin", "Hernandez", 27, 1.80),
            new Person("Laura", "Lopez", 62, 1.55),
            new Person("Michael", "Gonzalez", 38, 1.88),
            new Person("Nancy", "Wilson", 25, 1.63),
            new Person("Oscar", "Anderson", 49, 1.79)
    );

    public static final List employeeList = List.of(
            new Employee("Sara", "Clark", 31, 1.68, 65000, "Marketing"),
            new Employee("Tom", "Baker", 42, 1.80, 85000, "IT"),
            new Employee("Uma", "Perez", 24, 1.75, 55000, "Sales"),
            new Employee("Victor", "Lee", 55, 1.70, 110000, "Finance"),
            new Employee("Wendy", "Moore", 29, 1.63, 60000, "HR"),
            new Employee("Xavier", "Taylor", 36, 1.88, 95000, "Engineering"),
            new Employee("Yara", "Thomas", 21, 1.66, 48000, "Marketing"),
            new Employee("Zack", "Jackson", 48, 1.77, 105000, "IT"),
            new Employee("Amy", "White", 33, 1.71, 72000, "Sales"),
            new Employee("Ben", "Harris", 51, 1.85, 120000, "Finance"),
            new Employee("Cora", "Martin", 26, 1.60, 58000, "HR"),
            new Employee("Drew", "King", 40, 1.92, 98000, "Engineering"),
            new Employee("Eva", "Scott", 35, 1.74, 70000, "Marketing"),
            new Employee("Finn", "Green", 23, 1.79, 52000, "IT"),
            new Employee("Gia", "Adams", 59, 1.67, 130000, "Finance")
    );

    public static final List managerList = List.of(
            new Manager("Robert", "Hall", 45, 1.80, 150000, "IT", 101, true),
            new Manager("Patricia", "Young", 52, 1.68, 160000, "Finance", 102, true),
            new Manager("David", "Allen", 38, 1.85, 130000, "Marketing", 103, false),
            new Manager("Emily", "Wright", 41, 1.72, 145000, "Sales", 104, true),
            new Manager("Jason", "Lewis", 60, 1.78, 180000, "Engineering", 105, true),
            new Manager("Kim", "Robinson", 33, 1.65, 120000, "HR", 106, false),
            new Manager("Leo", "Walker", 49, 1.90, 170000, "IT", 107, true),
            new Manager("Mia", "Perez", 31, 1.70, 115000, "Marketing", 108, false),
            new Manager("Noah", "Carter", 54, 1.83, 175000, "Finance", 109, true),
            new Manager("Olivia", "Evans", 44, 1.62, 140000, "Sales", 110, true),
            new Manager("Paul", "Morris", 58, 1.77, 190000, "Engineering", 111, true),
            new Manager("Quinn", "Baker", 29, 1.75, 110000, "HR", 112, false),
            new Manager("Ryan", "Cook", 47, 1.86, 155000, "IT", 113, true),
            new Manager("Sofia", "Morgan", 36, 1.69, 135000, "Marketing", 114, true),
            new Manager("Tyler", "Bell", 50, 1.81, 165000, "Finance", 115, false)
    );

    public static void main(String[] args) {
        System.out.println("Process started");
        var data = processRawData(managerList);
        System.out.println("Raw data processed");
        System.out.println("Starting writing processed");
        ExcelWriter.writeToExcel(CLASS_NAME, data, DIR_PATH);
        System.out.println("Process finished");
    }

    public static List<String[]> processRawData(List list) {
        if (list == null) throw new IllegalArgumentException("List is null!");
        if (list.isEmpty()) throw new IllegalArgumentException("List is empty!");

        List<String[]> data = new ArrayList<>();
        Class<?> clazz = list.getFirst().getClass();
        CLASS_NAME = clazz.getName();

        data.add(ReflectionHandler.getClassFieldNames(clazz));

        for (Object o : list) {
            data.add(ReflectionHandler.getObjectFieldValues(o));
        }

        return data;
    }

}
