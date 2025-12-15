package com.intro.SpringIntro.repository;

import com.intro.SpringIntro.Entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long> {

    List<Employee> findByEname(String ename);

    List<Employee> findByJob(String job);
}
