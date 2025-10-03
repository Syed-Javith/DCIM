package com.rsj.cloud.factory;

import com.rsj.cloud.inventory.ContainerFactory;
import com.rsj.cloud.inventory.PhysicalServerFactory;
import com.rsj.cloud.inventory.VirtualServerFactory;
import com.rsj.cloud.repository.AuditRepository;
import com.rsj.cloud.service.ServerService;
import com.rsj.cloud.service.impl.ContainerService;
import com.rsj.cloud.service.impl.ServerServiceImpl;
import com.rsj.cloud.service.impl.VMService;
import com.rsj.cloud.util.AuditUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FactoryConfig {

    @Bean
    public AuditorFactory auditorFactory(AuditUtil auditUtil, AuditRepository auditRepository) {
        return new AuditorFactory(auditUtil, auditRepository);
    }

    @Bean
    public PhysicalServerFactory physicalServerFactory(ServerServiceImpl serverService) {
        return new PhysicalServerFactory(serverService);
    }

    @Bean
    public VirtualServerFactory virtualServerFactory(VMService serverService) {
        return new VirtualServerFactory(serverService);
    }

    @Bean
    public ContainerFactory containerFactory(ContainerService serverService) {
        return new ContainerFactory(serverService);
    }
}
