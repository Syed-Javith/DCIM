package com.rsj.cloud.audit;

import lombok.extern.java.Log;
import org.aspectj.lang.ProceedingJoinPoint;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.logging.Level;

@Log
public class MonitoringAuditor implements Auditor {
    @Override
    public void auditBefore(String url) throws Exception {
        log.log(Level.INFO, "Request received at {0} for {1}", new Object[]{LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()), url});
    }

    @Override
    public void auditAfter(String url) throws Exception {
        log.log(Level.INFO, "Request ended at {0} for {1}", new Object[]{LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()), url});
    }

    @Override
    public void auditError(String url, Exception exception) throws Exception {
        log.log(Level.INFO, "Request ended with error at %s for {0} - {1}", new Object[]{LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()), url, exception.getMessage()});
    }

    @Override
    public Object auditAround(String url, ProceedingJoinPoint joinPoint) throws Throwable {
        long startTimeMillis = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTimeMillis = System.currentTimeMillis();
        log.log(Level.INFO, "{0} took {1} ms to complete the request", new Object[]{ url, endTimeMillis-startTimeMillis });
        return result;
    }
}
