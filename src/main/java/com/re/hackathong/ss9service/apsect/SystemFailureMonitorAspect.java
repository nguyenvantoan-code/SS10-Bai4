package com.re.hackathong.ss9service.apsect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Aspect
@Component
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.re.hackathong.ss9service.service.OrderService.*(..))",
            throwing = "ex"
    )
    public void monitorFailure(Exception ex) {

        try {

            String requestId = UUID.randomUUID().toString();

            MDC.put("requestId", requestId);

            log.error(
                    "System failure detected. requestId={}, message={}",
                    requestId,
                    ex.getMessage(),
                    ex
            );

        } finally {

            MDC.clear();

        }
    }
}