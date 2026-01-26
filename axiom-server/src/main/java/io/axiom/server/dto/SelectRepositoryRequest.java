package io.axiom.server.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SelectRepositoryRequest {
    @NotBlank(message = "Path cannot be blank")
    private String path;
}
