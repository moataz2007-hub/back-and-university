package com.moatazuniversity.moataz_university_backend.student.paymentandfees.dto;

import java.util.List;

public record FeesPageResponseDTO(
        List<FeesResponseDTO> fees,
        FeeSummaryDTO summary
) {}