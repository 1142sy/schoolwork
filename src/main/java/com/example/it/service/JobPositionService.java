package com.example.it.service;

import com.example.it.entity.JobPosition;
import com.example.it.repository.JobPositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class JobPositionService {

    @Autowired
    private JobPositionRepository jobPositionRepository;

    // 添加岗位
    @Transactional
    public JobPosition addJobPosition(JobPosition jobPosition) {
        return jobPositionRepository.save(jobPosition);
    }

    // 获取所有岗位
    public List<JobPosition> getAllJobPositions() {
        return jobPositionRepository.findAll();
    }

    // 根据ID获取岗位
    public Optional<JobPosition> getJobPositionById(Long id) {
        return jobPositionRepository.findById(id);
    }

    // 更新岗位信息
    @Transactional
    public JobPosition updateJobPosition(Long id, JobPosition jobPosition) {
        Optional<JobPosition> existingJob = jobPositionRepository.findById(id);
        if (existingJob.isPresent()) {
            JobPosition job = existingJob.get();
            job.setCompanyName(jobPosition.getCompanyName());
            job.setPositionName(jobPosition.getPositionName());
            job.setSalary(jobPosition.getSalary());
            job.setRequirements(jobPosition.getRequirements());
            return jobPositionRepository.save(job);
        }
        return null;
    }

    // 删除岗位
    @Transactional
    public boolean deleteJobPosition(Long id) {
        if (jobPositionRepository.existsById(id)) {
            jobPositionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // 根据企业名称筛选
    public List<JobPosition> searchByCompanyName(String companyName) {
        return jobPositionRepository.findByCompanyNameContaining(companyName);
    }

    // 根据岗位名称筛选
    public List<JobPosition> searchByPositionName(String positionName) {
        return jobPositionRepository.findByPositionNameContaining(positionName);
    }

    // 根据企业名称和岗位名称筛选
    public List<JobPosition> searchByCompanyAndPosition(String companyName, String positionName) {
        return jobPositionRepository.findByCompanyNameContainingAndPositionNameContaining(companyName, positionName);
    }
}