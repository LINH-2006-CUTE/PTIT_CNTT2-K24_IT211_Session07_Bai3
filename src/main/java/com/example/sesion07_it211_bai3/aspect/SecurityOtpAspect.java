package com.example.sesion07_it211_bai3.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityOtpAspect {
    private boolean verifyOtp(String otp) {
        return "123456".equals(otp);
    }

    @Around("@annotation(com.example.aopdemo.annotation.RequiresOTP)")
    public Object checkOtpAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String[] parameterNames = signature.getParameterNames();
        String otpValue = null;
        for (int i = 0; i < parameterNames.length; i++) {
            if ("otp".equals(parameterNames[i])) {
                otpValue = (String) args[i];
                break;
            }
        }
        if (otpValue == null || otpValue.trim().isEmpty()) {
            throw new RuntimeException("Mã OTP không được để trống ");
        }

        if (!verifyOtp(otpValue)) {
            String methodName = signature.getMethod().getName();
            return methodName.equals("withdraw") ? "Rút tiền thất bại: Sai OTP" : "Chuyển khoản thất bại: Sai OTP";
        }

        return joinPoint.proceed();
    }
}