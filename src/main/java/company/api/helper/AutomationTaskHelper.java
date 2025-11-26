package company.api.helper;

import company.api.configuration.Config;
import company.api.models.request.PlayerRequestDTO;
import company.api.models.response.PlayerResponseDTO;
import company.api.services.AutomationTaskApi;
import company.api.utils.RandomValueUtils;

import java.util.HashMap;

public class AutomationTaskHelper {
    private final AutomationTaskApi automationTaskApi = new AutomationTaskApi(Config.getProperty("token"));

    public HashMap<String, PlayerResponseDTO> createPlayers(int count) {
        var createdPlayers = new HashMap<String, PlayerResponseDTO>();
        for (int i = 0; i < count; i++) {
            var newPlayer = automationTaskApi.registerPlayer(PlayerRequestDTO.builder()
                    .currencyCode(RandomValueUtils.getCurrencyCode())
                    .email(RandomValueUtils.getEmailAddress())
                    .name(RandomValueUtils.getString())
                    .passwordChange(RandomValueUtils.getString())
                    .passwordRepeat(RandomValueUtils.getString())
                    .surname(RandomValueUtils.getString())
                    .username(RandomValueUtils.getString())
                    .build());
            createdPlayers.put(newPlayer.getId(), newPlayer);
        }
        return createdPlayers;
    }
}
