package company.api.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import company.api.models.BaseModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserWithTokenResponseDTO {
    private UserDTO user;
    private String accessToken;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class UserDTO extends BaseModel {
        private String id;
        private String email;
        private String name;
        private String surname;
        private String role;
        private String position;
        private String status;
        private Boolean isReport;
        private String comment;
        private String createBy;
        private String report;
        @JsonProperty("updated_at")
        private String updatedAt;
        @JsonProperty("created_at")
        private String createdAt;
        private boolean feedback;
        @JsonProperty("finished_at")
        private String finishedAt;
        private String linkedin;
        private String city;
        private String jira;
    }
}
