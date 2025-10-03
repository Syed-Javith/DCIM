package com.rsj.cloud.repository.inventory;

import com.rsj.cloud.model.inventory.Server;
import com.rsj.cloud.model.inventory.VirtualServer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VMRepository extends JpaRepository<VirtualServer, Long> {
    List<Server> findByRackId(Long rackId);
}
