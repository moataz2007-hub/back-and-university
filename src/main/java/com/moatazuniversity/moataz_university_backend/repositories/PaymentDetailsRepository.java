package com.moatazuniversity.moataz_university_backend.repositories;

import com.moatazuniversity.moataz_university_backend.entities.PaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentDetailsRepository extends JpaRepository<PaymentDetails, Long> {

    List<PaymentDetails> findByPaymentId(Long paymentId);

    List<PaymentDetails> findByFeeId(Long feeId);

}