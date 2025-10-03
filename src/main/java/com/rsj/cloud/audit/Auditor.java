package com.rsj.cloud.audit;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;

public interface Auditor {
    void auditBefore(String url) throws Exception;

    void auditAfter(String url)  throws Exception;

    void auditError(String url, Exception exception) throws Exception;

    default Object auditAround(String url, ProceedingJoinPoint jp) throws Throwable {
        return jp.proceed();
    }
}
