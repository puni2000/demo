package com.intro.SpringIntro.service;

import com.intro.SpringIntro.Entities.Employee;
import com.intro.SpringIntro.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {

    EmployeeDTO saveEmployee(EmployeeDTO emp);

    EmployeeDTO getEmpById(Long id);

    List<EmployeeDTO> getAllEmployee();

    String deleteById(Long id);

    EmployeeDTO updateById(EmployeeDTO dto, Long id);

    EmployeeDTO partialUpdate(EmployeeDTO dto, Long id);

    List<EmployeeDTO> getByName(String ename);

    List<EmployeeDTO> getByJob(String job);
}
