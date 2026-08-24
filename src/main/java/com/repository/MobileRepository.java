package com.repository;

import com.entity.MobileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MobileRepository extends JpaRepository<MobileEntity, Long> {
}
