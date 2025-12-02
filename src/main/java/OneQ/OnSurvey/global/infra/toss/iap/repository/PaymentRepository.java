package OneQ.OnSurvey.global.infra.toss.iap.repository;

import OneQ.OnSurvey.global.infra.toss.iap.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {
    Optional<Payment> findByOrderId(String orderId);
    List<Payment> findPaymentsByUserKeyOrderByDate(Long userKey);
    void save(Payment payment);
}
