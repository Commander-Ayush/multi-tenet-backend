package com.growthmul.app.lawnmover_fs.repository;

import com.growthmul.app.lawnmover_fs.entity.BakeryOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BakeryOrderRepository extends JpaRepository<BakeryOrder, Long> {
    List<BakeryOrder> findByCompanyIdOrderBySubmittedAtDescIdDesc(Long companyId);
    long countByCompanyId(Long companyId);
}
