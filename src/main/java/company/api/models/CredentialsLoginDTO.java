package company.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CredentialsLoginDTO extends BaseModel{

    @NotNull
    @JsonProperty("grant_type")
    private String grantType;

    @Size(min = 4)
    private String password;

    @Size(min = 4)
    private String username;
}

