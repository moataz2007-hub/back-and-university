//package com.moatazuniversity.moataz_university_backend.student.paymentandfees;
//
//import com.moatazuniversity.moataz_university_backend.student.paymentandfees.dto.FeesPageResponseDTO;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/api/fees")
//public class FeesController {
//
//    private final FeesService feesService;
//    FeesController(FeesService feesService)
//    {
//        this.feesService = feesService;
//    }
//
//    @GetMapping("/student/{studentId}")
//    public FeesPageResponseDTO getStudentFees(
//            @AuthenticationPrincipal UserDetails userDetails) {
//
//        return feesService.getStudentFeesWithSummary(userDetails.getUsername());
//    }
//}