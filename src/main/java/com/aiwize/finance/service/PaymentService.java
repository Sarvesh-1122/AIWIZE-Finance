
package com.aiwize.finance.service;

import com.aiwize.finance.dto.request.PaymentRequestDTO;
import com.aiwize.finance.dto.response.PaymentResponseDTO;

import java.util.List;

public interface PaymentService {

    PaymentResponseDTO createPayment(PaymentRequestDTO requestDTO);

    List<PaymentResponseDTO> getAllPayments();

    PaymentResponseDTO getPaymentById(Long paymentId);

    PaymentResponseDTO updatePayment(Long paymentId, PaymentRequestDTO requestDTO);

    void deletePayment(Long paymentId);

    List<PaymentResponseDTO> getPaymentsByLoanId(Long loanId);
}
