package com.ms.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Quando utilizamos records, todos os atributos utilizados na requisição virão como parâmentros
public record UserRecordDto(@NotBlank String name,
                             @NotBlank @Email String email) {
    
}
