package com.moatazuniversity.moataz_university_backend.student.paymentandfees.dto;

import java.math.BigDecimal;

public record FeeSummaryDTO(
        BigDecimal totalFees,
        BigDecimal paidAmount,
        BigDecimal outstandingBalance
) {}