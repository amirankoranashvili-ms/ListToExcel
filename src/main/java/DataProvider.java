import entities.Manager;
import net.datafaker.Faker;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DataProvider {

    private static final Faker faker = new Faker();

    static List<Object> provideManagers(int count) {
        return IntStream.range(1, count + 1)
                .mapToObj(i -> (Object) new Manager(
                        faker.name().firstName(),
                        faker.name().lastName(),
                        faker.number().numberBetween(20, 50),
                        faker.number().randomDouble(2, 1, 2),
                        faker.number().numberBetween(500, 3000),
                        faker.name().title(),
                        i,
                        faker.bool().bool()
                ))
                .toList();
    }

}
