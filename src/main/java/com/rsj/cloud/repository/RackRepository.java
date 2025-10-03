package com.rsj.cloud.repository;


import com.rsj.cloud.model.inventory.Rack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RackRepository extends JpaRepository<Rack, Long> {}