package com.example.it.controller;

import com.example.it.entity.JobPosition;
import com.example.it.service.JobPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobPositionController {

    @Autowired
    private JobPositionService jobPositionService;

    // 添加岗位
    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition jobPosition) {
        JobPosition savedJob = jobPositionService.addJobPosition(jobPosition);
        return new ResponseEntity<>(savedJob, HttpStatus.CREATED);
    }

    // 获取所有岗位
    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {
        List<JobPosition> jobs = jobPositionService.getAllJobPositions();
        return new ResponseEntity<>(jobs, HttpStatus.OK);
    }

    // 根据ID获取岗位
    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long id) {
        Optional<JobPosition> job = jobPositionService.getJobPositionById(id);
        return job.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 更新岗位信息
    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long id, @RequestBody JobPosition jobPosition) {
        JobPosition updatedJob = jobPositionService.updateJobPosition(id, jobPosition);
        if (updatedJob != null) {
            return new ResponseEntity<>(updatedJob, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 删除岗位
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobPosition(@PathVariable Long id) {
        boolean deleted = jobPositionService.deleteJobPosition(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 筛选查询 - 根据企业名称或岗位名称
    @GetMapping("/search")
    public ResponseEntity<List<JobPosition>> searchJobPositions(
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String positionName) {

        List<JobPosition> jobs;

        if (companyName != null && positionName != null) {
            jobs = jobPositionService.searchByCompanyAndPosition(companyName, positionName);
        } else if (companyName != null) {
            jobs = jobPositionService.searchByCompanyName(companyName);
        } else if (positionName != null) {
            jobs = jobPositionService.searchByPositionName(positionName);
        } else {
            jobs = jobPositionService.getAllJobPositions();
        }

        return new ResponseEntity<>(jobs, HttpStatus.OK);
    }
}