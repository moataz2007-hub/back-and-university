package com.moatazuniversity.moataz_university_backend.student.paymentandfees.dto;

import java.math.BigDecimal;

public record FeesResponseDTO (
        Long id,
    String feeName,
    BigDecimal amount,
    BigDecimal paidAmount,
    BigDecimal remainingAmount,
    String status
) {}