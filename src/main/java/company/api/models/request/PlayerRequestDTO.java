package company.api.models.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import company.api.models.BaseModel;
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
public class PlayerRequestDTO extends BaseModel {

    @NotNull
    @JsonProperty("currency_code")
    private String currencyCode;

    @NotNull
    private String email;

    @NotNull
    private String name;

    @NotNull
    @Size(min = 4)
    @JsonProperty("password_change")
    private String passwordChange;

    @NotNull
    @Size(min = 4)
    @JsonProperty("password_repeat")
    private String passwordRepeat;

    @NotNull
    private String surname;

    @NotNull
    @Size(min = 4)
    private String username;
}

