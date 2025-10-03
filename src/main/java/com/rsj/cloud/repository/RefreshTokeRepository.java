package com.rsj.cloud.repository;

import com.rsj.cloud.model.uac.RefreshToken;
import com.rsj.cloud.model.uac.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RefreshTokeRepository extends JpaRepository<RefreshToken, Long> {
    void deleteByUser(User user);
}
