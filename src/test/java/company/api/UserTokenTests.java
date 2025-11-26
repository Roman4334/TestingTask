package company.api;

import company.api.base.BaseApiTest;
import company.api.configuration.Config;
import company.api.services.TesterApi;
import company.api.models.CredentialsDTO;
import org.testng.annotations.Test;

import static io.qameta.allure.Allure.step;
import static company.api.assertions.CustomAssertions.assertNotEmpty;

public class UserTokenTests extends BaseApiTest {
    private final TesterApi testerApi = new TesterApi();

    @Test(testName = "[TC1] Get user token")
    public void getUserTokenPositive() {
        var token = step("Get access token by user", () ->
                testerApi.postUserAccessToken(new CredentialsDTO(
                                Config.getProperty("userEmail"),
                                Config.getProperty("userPassword")))
                        .getAccessToken()
        );

        step("Check that access_token is not empty", () -> {
            assertNotEmpty(token, "token should not be empty");
        });
    }
}

