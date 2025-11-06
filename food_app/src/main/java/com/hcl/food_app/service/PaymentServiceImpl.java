package com.hcl.food_app.service;

import com.hcl.food_app.DTO.PaymentDTO;
import com.hcl.food_app.entity.Payment;
import com.hcl.food_app.repository.PaymentRepository;
import com.hcl.food_app.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    private PaymentDTO convertToDTO(Payment payment) {
        return new PaymentDTO(
            payment.getPaymentId(),
            payment.getPaymentMethod(),
            payment.getPaymentStatus(),
            payment.getPaymentDate(),
            payment.getAmount()
        );
    }

    private Payment convertToEntity(PaymentDTO dto) {
        Payment payment = new Payment();
        payment.setPaymentId(dto.getPaymentId());
        payment.setPaymentMethod(dto.getPaymentMethod());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setPaymentDate(dto.getPaymentDate());
        payment.setAmount(dto.getAmount());
        return payment;
    }

    @Override
    public PaymentDTO createPayment(PaymentDTO paymentDTO) {
        Payment payment = convertToEntity(paymentDTO);
        return convertToDTO(paymentRepository.save(payment));
    }

    @Override
    public PaymentDTO getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentDTO updatePayment(Long id, PaymentDTO paymentDTO) {
        return paymentRepository.findById(id)
                .map(existing -> {
                    existing.setPaymentMethod(paymentDTO.getPaymentMethod());
                    existing.setPaymentStatus(paymentDTO.getPaymentStatus());
                    existing.setPaymentDate(paymentDTO.getPaymentDate());
                    existing.setAmount(paymentDTO.getAmount());
                    return convertToDTO(paymentRepository.save(existing));
                }).orElse(null);
    }

    @Override
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}