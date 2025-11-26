package company.api.assertions;

import org.testng.Assert;

import java.util.List;

public class CustomAssertions {
    public static void assertNotEmpty(String actual, String message) {
        if (actual == null || actual.trim().isEmpty()) {
            Assert.fail(message + " - String is null or empty");
        }
    }

    public static <T> void assertListIsEmpty(List<T> list) {
            Assert.assertEquals(list.size(), 0, "List of elements is not empty");
    }
}
