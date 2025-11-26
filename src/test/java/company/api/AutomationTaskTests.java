package company.api;

import company.api.assertions.CustomAssertions;
import company.api.configuration.Config;
import company.api.helper.AutomationTaskHelper;
import company.api.models.request.PlayerRequestOneDTO;
import company.api.models.response.PlayerResponseDTO;
import company.api.services.AutomationTaskApi;
import org.apache.http.HttpStatus;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Comparator;
import java.util.HashMap;

import static io.qameta.allure.Allure.step;
import static org.testng.Assert.assertEquals;

public class AutomationTaskTests {
    private final AutomationTaskApi automationTaskApi = new AutomationTaskApi(Config.getProperty("token"));
    private final AutomationTaskHelper automationTaskHelper = new AutomationTaskHelper();
    private final HashMap<String, PlayerResponseDTO> createdPlayersData = new HashMap<>();

    @BeforeClass
    void prepareTestData() {
        createdPlayersData.putAll(automationTaskHelper.createPlayers(3));
    }

    @AfterClass
    void clearTestData() {
        var allCreatedPlayers = automationTaskApi.getAllPlayerProfiles();
        for (PlayerResponseDTO player : allCreatedPlayers) {
            automationTaskApi
                    .deletePlayerProfileUnchecked(player.getId())
                    .then().statusCode(HttpStatus.SC_OK);
        }
    }

    @DataProvider(name = "numberOfCreatedPlayers")
    public Object[][] numberOfCreatedPlayers() {
        return new Object[][]{{12}};
    }

    @Test(testName = "[TC2] Register players", dataProvider = "numberOfCreatedPlayers")
    public void registerPlayers(Integer numberOfPlayers) {
        var registeredPlayers = new HashMap<String, PlayerResponseDTO>();

        step("Register players", () -> {
            registeredPlayers.putAll(automationTaskHelper.createPlayers(numberOfPlayers));
        });

        step("Check registered players", () -> {
            for (PlayerResponseDTO player : registeredPlayers.values()) {
                step(String.format("Check player with id=%s fields", player.getId()), () -> {
                    SoftAssert softAssert = new SoftAssert();
                    softAssert.assertNotNull(player.getId(), "'id' should not be null");
                    softAssert.assertNotNull(player.getEmail(), "'email' should not be null");
                    softAssert.assertNotNull(player.getUsername(), "'username' should not be null");
                    softAssert.assertNotNull(player.getName(), "'name' should not be null");
                    softAssert.assertNotNull(player.getSurname(), "'surname' should not be null");
                    softAssert.assertAll();
                });
            }
        });
    }

    @Test(testName = "[TC3] Get created player profile")
    public void getCreatedPlayerProfile() {
        var registeredPlayer = step("Register player", () ->
                automationTaskHelper.createPlayers(1)).values().stream().findFirst().get();

        step("Get registered player proffile", () -> {
            var playerProfileResponse = automationTaskApi
                    .getPlayerProfileUnchecked(PlayerRequestOneDTO.builder().email(registeredPlayer.getEmail()).build());
            step("Check player profile fields", () -> {
                var playerProfile = playerProfileResponse.as(PlayerResponseDTO.class);
                SoftAssert softAssert = new SoftAssert();
                softAssert.assertEquals(playerProfileResponse.statusCode(), HttpStatus.SC_OK, "Status code is not correct");
                softAssert.assertEquals(playerProfile.getId(), registeredPlayer.getId(), "'id' aren't equals");
                softAssert.assertEquals(playerProfile.getEmail(), registeredPlayer.getEmail(), "'email' aren't equals");
                softAssert.assertEquals(playerProfile.getUsername(), registeredPlayer.getUsername(), "'username' aren't equals");
                softAssert.assertEquals(playerProfile.getName(), registeredPlayer.getName(), "'name' aren't equals");
                softAssert.assertEquals(playerProfile.getSurname(), registeredPlayer.getSurname(), "'surname' aren't equals");
                softAssert.assertAll();
            });
        });
    }

    @Test(testName = "[TC4] Get all players and sort them by name")
    public void getAllPlayersProfileAndSortByName() {
        var allPlayersFromResponse = step("Get all player profiles",
                automationTaskApi::getAllPlayerProfiles);
        var sortedByNamePlayers = allPlayersFromResponse.stream()
                .sorted(Comparator.comparing(PlayerResponseDTO::getName))
                .toList();
        step("Check that all players are sorted by name", () -> {
            assertEquals(sortedByNamePlayers, allPlayersFromResponse, "Players are not sorted in response");
        });
    }

    @Test(testName = "[TC5][TC6] Delete all players and check that list is empty")
    public void deleteAllPlayersAndCheckThatListIsEmpty() {
        var allPlayers = step("Get all created users",
                automationTaskApi::getAllPlayerProfiles);

        step("Delete all players", () -> {
            for (PlayerResponseDTO player : allPlayers) {
                step(String.format("Delete player with id: %s", player.getId()), () -> {
                    automationTaskApi
                            .deletePlayerProfileUnchecked(player.getId())
                            .then().statusCode(HttpStatus.SC_OK);
                });
            }
        });

        step("Check that all players were deleted", () -> {
            var players = automationTaskApi.getAllPlayerProfiles();
            CustomAssertions.assertListIsEmpty(players);
        });
    }
}
