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
    public ResponseEntity<List<EmployeeDTO>> getAllEmp(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAllEmployee());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
    }

    @PutMapping("/updateById/{id}")
    public ResponseEntity<EmployeeDTO> updateEmp(@RequestBody EmployeeDTO dto,@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.updateById(dto,id));
    }

    @PatchMapping("/patchMapping/{id}")
    public ResponseEntity<EmployeeDTO> partialUpdate(@RequestBody EmployeeDTO dto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.partialUpdate(dto,id));
    }

    @GetMapping("/getByName/{ename}")
    public ResponseEntity<List<EmployeeDTO>> getByEname(@PathVariable String ename){
        return ResponseEntity.status(HttpStatus.OK).body(service.getByName(ename));
    }

    @GetMapping("/getByJob/{job}")
    public ResponseEntity<List<EmployeeDTO>> getByJob(@PathVariable String job){
        return ResponseEntity.status(HttpStatus.OK).body(service.getByJob(job));
    }




}
