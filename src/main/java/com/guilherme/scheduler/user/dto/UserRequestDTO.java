package com.guilherme.scheduler.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(
        @NotBlank(message = "Informe o nome") @Size(max = 150, message = "O nome pode ter no máximo 150 caracteres") String name,
        @NotBlank(message = "Informe a senha") @Size(min = 8, max = 72, message = "A senha deve ter entre 8 e 72 caracteres") String password,
        @NotBlank(message = "Informe o telefone") @Pattern(regexp = "^\\+\\d{13}$", message = "Telefone inválido. Use o formato +5534999999999") String phone) {
}
