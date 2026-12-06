package com.guilherme.scheduler.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto(
        @NotBlank(message = "Informe o telefone") String phone,
        @NotBlank(message = "Informe a senha") String password
) {
}
