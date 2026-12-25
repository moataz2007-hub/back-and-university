//package com.moatazuniversity.moataz_university_backend.student.paymentandfees;
//
//import com.moatazuniversity.moataz_university_backend.entities.Fees;
//import com.moatazuniversity.moataz_university_backend.repositories.FeesRepository;
//import com.moatazuniversity.moataz_university_backend.repositories.PaymentDetailsRepository;
//import com.moatazuniversity.moataz_university_backend.student.paymentandfees.dto.FeeSummaryDTO;
//import com.moatazuniversity.moataz_university_backend.student.paymentandfees.dto.FeesPageResponseDTO;
//import com.moatazuniversity.moataz_university_backend.student.paymentandfees.dto.FeesResponseDTO;
//
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class FeesService {
//
//    private final FeesRepository feeRepository;
//    private final PaymentDetailsRepository paymentDetailsRepository;
//
//    public FeesPageResponseDTO getStudentFeesWithSummary(String studentId) {
//
//        List<Fees> fees = feeRepository.findByStudentId(studentId);
//
//        BigDecimal totalFees = BigDecimal.ZERO;
//        BigDecimal totalPaid = BigDecimal.ZERO;
//
//        List<FeesResponseDTO> feesList = fees.stream().map(fee -> {
//
//            BigDecimal paidAmount =
//                  paymentDetailsRepository.getTotalPaidByFeeId(fee.getId());
//
//            if (paidAmount == null) {
//                paidAmount = BigDecimal.ZERO;
//            }
//
//            BigDecimal remainingAmount =
//                    fee.getAmount().subtract(paidAmount);
//
//            String status = calculateFeeStatus(
//                    fee.getAmount(),
//                    paidAmount,
//                    fee.getDueDate()
//            );
//
//            return new FeesResponseDTO(
//                    fee.getId(),
//                    fee.getFeeName(),
//                    fee.getAmount(),
//                    paidAmount,
//                    remainingAmount,
//                    status
//            );
//
//        }).toList();
//
//        for (FeesResponseDTO fee : feesList) {
//            totalFees = totalFees.add(fee.amount());
//            totalPaid = totalPaid.add(fee.paidAmount());
//        }
//
//        BigDecimal outstandingBalance = totalFees.subtract(totalPaid);
//
//        FeeSummaryDTO summary = new FeeSummaryDTO(
//                totalFees,
//                totalPaid,
//                outstandingBalance
//        );
//
//        return new FeesPageResponseDTO(feesList, summary);
//    }
//
//    private String calculateFeeStatus(
//            BigDecimal amount,
//            BigDecimal paidAmount,
//            LocalDate dueDate) {
//
//        BigDecimal remaining = amount.subtract(paidAmount);
//
//        if (remaining.compareTo(BigDecimal.ZERO) == 0) {
//            return "PAID";
//        }
//
//        if (paidAmount.compareTo(BigDecimal.ZERO) > 0) {
//            return "PARTIALLY_PAID";
//        }
//
//        if (LocalDate.now().isAfter(dueDate)) {
//            return "OVERDUE";
//        }
//
//        return "PENDING";
//    }
//}