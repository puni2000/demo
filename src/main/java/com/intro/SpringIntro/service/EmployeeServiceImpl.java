package com.intro.SpringIntro.service;

import com.intro.SpringIntro.Entities.Employee;
import com.intro.SpringIntro.Exception.EmptyListException;
import com.intro.SpringIntro.Exception.ResourceNotFoundException;
import com.intro.SpringIntro.dto.EmployeeDTO;
import com.intro.SpringIntro.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepo repo;

    private final ModelMapper modelMapper;

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO empDto) {

        //converting dto to entity
        Employee empEntity = modelMapper.map(empDto,Employee.class);

        //saving the entity
        Employee savedEmp = repo.save(empEntity);

        //converting saved entity to dto and returning it.
        return modelMapper.map(savedEmp,EmployeeDTO.class);



    }

    @Override
    public EmployeeDTO getEmpById(Long id) {

        Employee empEntity =  repo.findById(id)
                .orElseThrow(()-> {
                    return new NoSuchElementException("Employee with id "+id+" doesn't exists!!");
                });

        return modelMapper.map(empEntity,EmployeeDTO.class);
    }

    @Override
    public List<EmployeeDTO> getAllEmployee() {
        List<Employee> empList = repo.findAll();

        if(empList.isEmpty())
            throw new EmptyListException("Employees Do not exists.Please add employees!!");

        return  empList
                    .stream()
                    .map((emp)-> modelMapper.map(emp,EmployeeDTO.class))
                    .collect(Collectors.toList());
    }

    @Override
    public String deleteById(Long id) {
        if(repo.existsById(id)){
            repo.deleteById(id);
            return "Deleted Successfully";
        }
        throw new ResourceNotFoundException("Employee with id "+id+" do not exists!!");
    }

    @Override
    public EmployeeDTO updateById(EmployeeDTO dto, Long id) {
        Employee emp = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("No employee exist by the id "+id));

            emp.setEname(dto.getEname());
            emp.setJob(dto.getJob());

            Employee updatedEmp = repo.save(emp);

            return modelMapper.map(updatedEmp, EmployeeDTO.class);


    }

    @Override
    public EmployeeDTO partialUpdate(EmployeeDTO dto, Long id) {
        Employee emp = repo.findById(id).orElseThrow(()-> new NoSuchElementException("No such emp exists!!"));

            modelMapper.getConfiguration().setSkipNullEnabled(true);

            modelMapper.map(dto,emp);

            Employee updatedEmp =  repo.save(emp);
            return modelMapper.map(updatedEmp, EmployeeDTO.class);

    }

    @Override
    public List<EmployeeDTO> getByName(String ename) {
        List<Employee> empList= repo.findByEname(ename);

        if(empList.isEmpty())
            throw new EmptyListException("Employees Do not exists by name "+ename);

        return empList.stream()
                .map((emp) -> modelMapper.map(emp, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getByJob(String job) {
        List<Employee> empList= repo.findByJob(job);

        if(empList.isEmpty())
            throw new EmptyListException("Employees Do not exists by job "+job);


        return empList.stream()
                .map((emp) -> modelMapper.map(emp, EmployeeDTO.class))
                .collect(Collectors.toList());
    }


}
