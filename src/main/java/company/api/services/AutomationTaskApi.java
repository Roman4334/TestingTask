package company.api.services;

import company.api.models.enums.Endpoints;
import company.api.models.request.PlayerRequestDTO;
import company.api.models.request.PlayerRequestOneDTO;
import company.api.models.response.PlayerResponseDTO;
import company.api.specification.Specification;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;

import java.util.List;

public class AutomationTaskApi extends BaseApiClient {
    public AutomationTaskApi(String token) {
        super(Endpoints.AUTOMATION_TASK.getBasePath(), Specification.getSpec().getAuthSpec(token));
    }

    public PlayerResponseDTO registerPlayer(PlayerRequestDTO playerRequestDTO) {
        return postAndExtract(Endpoints.CREATE.getBasePath(), playerRequestDTO, PlayerResponseDTO.class, HttpStatus.SC_CREATED);
    }

    public Response getPlayerProfileUnchecked(PlayerRequestOneDTO playerRequestOneDTO) {
        return post(Endpoints.GET_ONE.getBasePath(), playerRequestOneDTO);
    }

    public List<PlayerResponseDTO> getAllPlayerProfiles() {
        return getAndExtractList(Endpoints.GET_ALL.getBasePath(), PlayerResponseDTO.class, HttpStatus.SC_OK);
    }

    public Response deletePlayerProfileUnchecked(String playerId) {
        return delete(Endpoints.DELETE_ONE.getBasePath() + "/" + playerId);
    }
}
