package com.rsj.cloud.audit;

import com.rsj.cloud.model.Audit;
import com.rsj.cloud.repository.AuditRepository;
import com.rsj.cloud.util.AuditUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.logging.Level;

@Log
@RequiredArgsConstructor
@Component
public class LogAuditor implements Auditor {

    private final AuditUtil auditUtil;
    private final AuditRepository auditRepository;

    @Override
    public void auditBefore(String url) throws Exception {
        log.log(Level.INFO, "{0} - being accessed.", new Object[]{url});
    }

    @Override
    public void auditAfter(String url) throws Exception {
        String successMsg = auditUtil.getSuccessMsg(url);
        log.log(Level.INFO, "{0} - {1}", new Object[]{url, successMsg});
        Audit audit = new Audit();
        audit.setDetails(successMsg);
        audit.setAction(url);
        audit.setTimestamp(Instant.now());
        audit.setUsername(auditUtil.getUserName());
        auditRepository.save(audit);
    }

    @Override
    public void auditError(String url, Exception exception) throws Exception {
        log.log(Level.SEVERE, "{0} - {1}", new Object[]{url, exception.getMessage()});
        Audit audit = new Audit();
        audit.setAction(url);
        audit.setDetails(auditUtil.getErrorMsg(url));
        audit.setTimestamp(Instant.now());
        audit.setUsername(auditUtil.getUserName());
        auditRepository.save(audit);
    }
}
