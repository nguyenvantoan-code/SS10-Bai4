package com.re.hackathong.ss9service.service;

import com.re.hackathong.ss9service.dto.PaymentRequest;
import com.re.hackathong.ss9service.entity.Order;
import com.re.hackathong.ss9service.entity.UserAccount;
import com.re.hackathong.ss9service.repository.OrderRepository;
import com.re.hackathong.ss9service.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public void pay(PaymentRequest request) {

        try {

            Order order = orderRepository.findById(
                    request.getOrderId()
            ).orElse(null);

            if (order == null) {

                log.warn(
                        "Không tìm thấy order id={}",
                        request.getOrderId()
                );

                return;
            }

            if (!order.getUser().getId().equals(
                    request.getUserId())) {

                log.warn(
                        "User {} cố thanh toán order {} không thuộc quyền sở hữu",
                        request.getUserId(),
                        request.getOrderId()
                );

                return;
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn(
                        "Order {} đã thanh toán trước đó",
                        order.getId()
                );

                return;
            }

            UserAccount account =
                    accountRepository.findByUserId(
                            request.getUserId()
                    ).orElse(null);

            if (account == null) {

                log.warn(
                        "Không tìm thấy tài khoản user={}",
                        request.getUserId()
                );

                return;
            }

            if (request.getAmount() == 9999) {

                throw new RuntimeException(
                        "Đứt kết nối DB"
                );
            }

            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Số dư không đủ. userId={}",
                        request.getUserId()
                );

                return;
            }

            account.setBalance(
                    account.getBalance()
                            - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công. orderId={}, userId={}, amount={}",
                    request.getOrderId(),
                    request.getUserId(),
                    request.getAmount()
            );

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống khi thanh toán orderId={}",
                    request.getOrderId(),
                    e
            );

            throw e;
        }
    }
}