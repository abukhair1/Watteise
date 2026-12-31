package com.wattwise.reading;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record CreateReadingRequest(
    @NotBlank @Size(max=100) String homeName,
    @NotBlank @Pattern(regexp="\\d{4}-(0[1-9]|1[0-2])", message="readingMonth must use YYYY-MM format") String readingMonth,
    @NotNull @Min(0) @Max(100000) Integer units,
    @NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) BigDecimal ratePerUnit
) {}
