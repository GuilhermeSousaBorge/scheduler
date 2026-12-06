package com.guilherme.scheduler.user.dto;

import com.guilherme.scheduler.user.model.enums.Role;
import jakarta.validation.constraints.NotNull;

public record ChangeRoleRequestDTO(
        @NotNull(message = "Informe o papel") Role role
) {
}
