package company.api.utils;

import com.github.javafaker.Faker;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Random;

@UtilityClass
public class RandomValueUtils {
    private final Faker FAKER = new Faker();
    private final Random RANDOM = new Random();
    private final String PREFIX = "test_";

    public String getEmailAddress() {
        return PREFIX + FAKER.internet().emailAddress();
    }

    public String getCurrencyCode() {
        return FAKER.currency().code();
    }

    public String getString() {
        return PREFIX + RandomStringUtils.insecure().nextAlphanumeric(nextInt(1, 15));
    }

    public int nextInt(int from, int to) {
        return RANDOM.nextInt(from, to);
    }
}
