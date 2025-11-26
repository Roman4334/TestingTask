package company.api.services;

import company.api.models.CredentialsDTO;
import company.api.models.enums.Endpoints;
import company.api.models.response.UserWithTokenResponseDTO;
import org.apache.http.HttpStatus;

public class TesterApi extends BaseApiClient {
    public TesterApi() {
        super(Endpoints.TESTER.getBasePath());
    }

    public UserWithTokenResponseDTO postUserAccessToken(CredentialsDTO credentialsDTO) {
        return postAndExtract(Endpoints.LOGIN.getBasePath(), credentialsDTO, UserWithTokenResponseDTO.class, HttpStatus.SC_CREATED);
    }
}
