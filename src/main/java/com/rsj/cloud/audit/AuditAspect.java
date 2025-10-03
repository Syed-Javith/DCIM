package com.rsj.cloud.audit;

import com.rsj.cloud.audit.annotations.Auditable;
import com.rsj.cloud.audit.annotations.Loggable;
import com.rsj.cloud.factory.AuditorFactory;
import com.rsj.cloud.util.AuditUtil;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Objects;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditorFactory auditorFactory;

    @Pointcut("@annotation(com.rsj.cloud.audit.annotations.Loggable) || @annotation(com.rsj.cloud.audit.annotations.Monitorable) || @annotation(com.rsj.cloud.audit.annotations.Securable)")
    public void audits(){};

    @Before("audits()")
    public void doAudit(JoinPoint joinPoint) throws Throwable {
        Objects.requireNonNull(getAuditInstance(joinPoint)).auditBefore(getServletPath());
    }

    @AfterReturning(value = "audits()", argNames = "joinPoint")
    public void doAuditAfter(JoinPoint joinPoint) throws Throwable {
        Objects.requireNonNull(getAuditInstance(joinPoint)).auditAfter(getServletPath());
    }

    @AfterThrowing(pointcut = "audits()", throwing = "e")
    public void doAuditAfterThrowing(JoinPoint joinPoint, Exception e) throws Throwable {
        Objects.requireNonNull(getAuditInstance(joinPoint)).auditError(getServletPath(), e);
    }

    @Around("audits()")
    public Object doAuditAround(ProceedingJoinPoint joinPoint) throws Throwable {
        return Objects.requireNonNull(getAuditInstance(joinPoint)).auditAround(getServletPath(), joinPoint);
    }

    private Auditor getAuditInstance(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();

        Method targetMethod;
        try {
            targetMethod = joinPoint.getTarget()
                    .getClass()
                    .getMethod(signature.getName(), signature.getParameterTypes());
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }

        Annotation[] annotations = targetMethod.getAnnotations();
        for (Annotation annotation : annotations) {
            Auditor auditor = auditorFactory.getAuditor(annotation);
            if (auditor != null) {
                return auditor;
            }
        }
        return null;
    }

    private String getServletPath() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (requestAttributes != null) {
            return requestAttributes.getRequest().getServletPath();
        }
        return "";
    }
}
