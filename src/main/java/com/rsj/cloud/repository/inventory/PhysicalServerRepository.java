package com.rsj.cloud.repository.inventory;

import com.rsj.cloud.model.inventory.PhysicalServer;
import com.rsj.cloud.model.inventory.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhysicalServerRepository extends JpaRepository<PhysicalServer, Long> {
    List<Server> findByRackId(Long rackId);
}
