package com.example.it.repository;

import com.example.it.entity.JobPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobPositionRepository extends JpaRepository<JobPosition, Long> {

    // 根据企业名称查询
    List<JobPosition> findByCompanyNameContaining(String companyName);

    // 根据岗位名称查询
    List<JobPosition> findByPositionNameContaining(String positionName);

    // 根据企业名称和岗位名称查询
    List<JobPosition> findByCompanyNameContainingAndPositionNameContaining(String companyName, String positionName);
}