package com.bulk.BulkUpload.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bulk.BulkUpload.Entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    boolean existsByMobile(String mobile);
    boolean existsByEmail(String email);
}