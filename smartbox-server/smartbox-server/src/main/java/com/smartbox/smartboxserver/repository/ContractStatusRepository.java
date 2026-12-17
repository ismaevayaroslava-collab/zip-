package com.smartbox.smartboxserver.repository;

import com.smartbox.smartboxserver.entity.ContractStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractStatusRepository extends JpaRepository<ContractStatus, Integer> {
}