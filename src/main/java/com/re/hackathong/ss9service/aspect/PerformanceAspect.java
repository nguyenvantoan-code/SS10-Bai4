package com.re.hackathong.ss9service.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * AOP Aspect để đo thời gian thực thi các hàm trong InventoryService
 * - Log INFO: Thành công với thời gian thực thi
 * - Log WARN: Nếu thời gian > 500ms hoặc có lỗi nghiệp vụ
 * - Log ERROR: Nếu có lỗi hệ thống
 */
@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    private static final long SLOW_THRESHOLD_MS = 500;

    /**
     * Bao bọc tất cả các public method trong InventoryService
     */
    @Around("execution(* com.re.hackathong.ss9service.service.InventoryService.*(..))")
    public Object monitorPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        try {
            // Thực thi method
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;

            // ✅ Log INFO cho thành công
            log.info("Hàm {} chạy mất {} ms", methodName, executionTime);

            // ⚠️ Log WARN nếu chậm hơn 500ms
            if (executionTime > SLOW_THRESHOLD_MS) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            }

            return result;

        } catch (IllegalArgumentException e) {
            // ⚠️ Lỗi nghiệp vụ - Log WARN
            long executionTime = System.currentTimeMillis() - startTime;
            log.warn("[Business Error] Hàm {} - Lỗi: {} (Thời gian: {} ms)",
                methodName, e.getMessage(), executionTime);
            throw e;

        } catch (Exception e) {
            // ❌ Lỗi hệ thống - Log ERROR
            long executionTime = System.currentTimeMillis() - startTime;
            log.error("[System Error] Hàm {} - Lỗi: {} (Thời gian: {} ms)",
                methodName, e.getMessage(), executionTime, e);
            throw e;
        }
    }
}

