package pe.com.creditya.api.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UserResponse(
        String name,
        String lastName,
        LocalDate birthDate,
        String address,
        String phoneNumber,
        String email,
        BigDecimal baseSalary,
        Long idRole
) {
}
