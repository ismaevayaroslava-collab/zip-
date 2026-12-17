package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.BoxStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoxStatusRepository extends JpaRepository<BoxStatus, Integer> {
}