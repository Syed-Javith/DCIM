package com.rsj.cloud.factory;

import com.rsj.cloud.audit.Auditor;
import com.rsj.cloud.audit.LogAuditor;
import com.rsj.cloud.audit.MonitoringAuditor;
import com.rsj.cloud.audit.SecurityAuditor;
import com.rsj.cloud.audit.annotations.Auditable;
import com.rsj.cloud.audit.annotations.Loggable;
import com.rsj.cloud.audit.annotations.Monitorable;
import com.rsj.cloud.audit.annotations.Securable;
import com.rsj.cloud.repository.AuditRepository;
import com.rsj.cloud.util.AuditUtil;
import lombok.RequiredArgsConstructor;

import java.lang.annotation.Annotation;

@RequiredArgsConstructor
public class AuditorFactory {

    private final AuditUtil auditUtil;
    private final AuditRepository auditRepository;

    public Auditor getAuditor(Annotation annotation) {
        if (annotation == null) {
            return null;
        }
        String annName = annotation.annotationType().getName();
        if (annName.equals(Loggable.class.getName())) {
            return new LogAuditor(auditUtil, auditRepository);
        }
        if (annName.equals(Securable.class.getName())) {
            return new SecurityAuditor();
        }
        if (annName.equals(Monitorable.class.getName())) {
            return new MonitoringAuditor();
        }
        return null;
    }
}
