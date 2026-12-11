package com.ledger.ledger_service.DTO.Response;

public record RegisterResponse
(
    int userId,
    int userAuthId,
    String username,
    String firstName,
    String lastName,
    String email
) {
    
}
