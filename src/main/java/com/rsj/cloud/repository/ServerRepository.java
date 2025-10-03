package com.rsj.cloud.repository;

import com.rsj.cloud.model.inventory.Server;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
    List<Server> findByRackId(Long rackId);
}
