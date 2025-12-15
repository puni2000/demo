package com.intro.SpringIntro.controller;

import com.intro.SpringIntro.Entities.Employee;
import com.intro.SpringIntro.dto.EmployeeDTO;
import com.intro.SpringIntro.repository.EmployeeRepo;
import com.intro.SpringIntro.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor//defining constructor for final fields
public class EmployeeController {

    private final EmployeeService service;

//    public EmployeeController(EmployeeService service){
//        this.service = service;
//    }

    @PostMapping("/save")
    public ResponseEntity<EmployeeDTO> saveEmp(@RequestBody EmployeeDTO emp){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveEmployee(emp));
    }

    @GetMapping("/getEmp/{id}")
    public ResponseEntity<EmployeeDTO>  getEmp(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.getEmpById(id));
    }

    @GetMapping("/getAll")
    public List<EmployeeDTO> getAllEmp(){
        return service.getAllEmployee();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
    }

    @PutMapping("/updateById/{id}")
    public EmployeeDTO updateEmp(@RequestBody EmployeeDTO dto,@PathVariable Long id){
        return service.updateById(dto,id);
    }

    @PatchMapping("/patchMapping/{id}")
    public EmployeeDTO partialUpdate(@RequestBody EmployeeDTO dto, @PathVariable Long id){
        return service.partialUpdate(dto,id);
    }

    @GetMapping("/getByName/{ename}")
    public List<EmployeeDTO> getByEname(@PathVariable String ename){
        return service.getByName(ename);
    }

    @GetMapping("/getByJob/{job}")
    public List<EmployeeDTO> getByJob(@PathVariable String job){
        return service.getByJob(job);
    }




}
