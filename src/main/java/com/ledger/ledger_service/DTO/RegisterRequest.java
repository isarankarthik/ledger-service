package com.ledger.ledger_service.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank @Size (min = 3, max = 100) String username,
    @NotBlank @Email @Size(max=255) String email,
    @NotBlank @Size(min=8, max=100) String password,
    @NotBlank @Size(min=1, max=100) String firstName,
    @NotBlank @Size(min=1, max=100) String lastName,
    @NotNull Gender gender,
    @NotNull @Past LocalDate dateOfBirth

) {
}
