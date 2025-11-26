package company.api.models.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Endpoints {
    TESTER("/tester"),
    AUTOMATION_TASK("/automationTask"),
    CREATE("/create"),
    GET_ONE("/getOne"),
    GET_ALL("/getAll"),
    DELETE_ONE("/deleteOne"),
    LOGIN("/login");

    private final String basePath;
}
