package com.home.employeeapi.controller;

import com.home.employeeapi.entity.Employee;
import com.home.employeeapi.repository.EmployeeRepository;
import com.home.employeeapi.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    /*@GetMapping("/")
    public String home(){
        return "Employee API is running..";
    }*/

    @GetMapping()
    public List<Employee> employees(){
        return service.getAllEmployees();
    }

    /*@GetMapping("/employee")
    public Map<String, Object> getEmployee(){
        *//*Map<String, Object> emp = new HashMap<>();
        emp.put("id", 1);
        emp.put("name", "Ankita");
        emp.put("city", "Panipat");*//*
        return repository.findAll();
    }*/

    @PostMapping
    public Employee saveEmployee(@RequestBody Employee employee){
        return service.saveEmployee(employee);
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id){
        return service.getEmployeeById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
        service.deleteEmployee(id);
        return "Employee Deleted successfully";
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        return service.updateEmployee(id, employee);
    }

    @GetMapping("/instance")
    public String instance() {
        return System.getenv("HOSTNAME");
    }


}
