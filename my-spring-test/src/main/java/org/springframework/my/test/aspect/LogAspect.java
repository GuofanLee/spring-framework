package org.springframework.my.test.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * 请填写类的描述
 *
 * @author GuofanLee
 * @since 2025-11-13 10:55
 */
@Aspect
@Component
public class LogAspect {

    @Pointcut("execution(* org.springframework.my.test.service.impl.*.*(..))")
    public void pointcut() {}

    @Around("pointcut()")
    public Object around(ProceedingJoinPoint pjp) {
        Object result;
        try {
            System.out.println("环绕通知-前置通知");
            result = pjp.proceed();
            System.out.println("环绕通知-返回通知");
        } catch (Throwable throwable) {
            System.out.println("环绕通知-异常通知");
            throw new RuntimeException(throwable);
        } finally {
            System.out.println("环绕通知-后置通知");
        }
        return result;
    }

}
