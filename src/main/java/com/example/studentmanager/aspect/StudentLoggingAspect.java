package com.example.studentmanager.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class StudentLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(StudentLoggingAspect.class);

    // AOP @Before: Áp dụng cho tất cả các method trong Controller
    @Before("execution(* com.example.studentmanager.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());
        logger.info("[AOP-BEFORE] Đang vào Method: {} | Danh sách tham số: {}", methodName, args);
    }

    // AOP @AfterThrowing: Bắt và log thông tin khi Service hoặc Controller ném ngoại lệ
    @AfterThrowing(pointcut = "execution(* com.example.studentmanager..*.*(..))", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        String methodName = joinPoint.getSignature().getName();
        logger.error("[AOP-AFTER-THROWING] Method: [{}] ném ra lỗi ngoại lệ! Nội dung lỗi: {}", methodName, ex.getMessage());
    }

    // AOP @Around: Đo thời gian thực thi của Controller
    @Around("execution(* com.example.studentmanager.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();

        try {
            Object result = joinPoint.proceed();
            long duration = System.currentTimeMillis() - start;
            logger.info("[AOP-AROUND] Method: [{}] hoàn thành xử lý trong: {} ms", methodName, duration);
            return result;
        } catch (Throwable throwable) {
            long duration = System.currentTimeMillis() - start;
            logger.warn("[AOP-AROUND] Method: [{}] bị đứt đoạn sau {} ms do có lỗi xảy ra.", methodName, duration);
            throw throwable; // Bắt buộc re-throw để GlobalExceptionHandler xử lý tiếp
        }
    }
}

