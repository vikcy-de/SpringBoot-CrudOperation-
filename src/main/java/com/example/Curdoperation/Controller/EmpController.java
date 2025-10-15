package com.example.Curdoperation.Controller;

import com.example.Curdoperation.Service.EmpService;
import com.example.Curdoperation.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmpController {
    @Autowired
    EmpService empService;
    @GetMapping("login")
    public List<Employee> gert(){
     return empService.getEmployeeList();
    }
    @GetMapping("login/{index}")
    public Employee getr(@PathVariable("index") int id){
        return empService.getOneEmployee(id);
    }
    @PostMapping("add")
    public String addEmp(@RequestBody Employee employee){
        empService.addempo(employee);
        return "post Successfully";
    }
    @PutMapping("addone/{idd}")
    public String  update(@PathVariable("idd")  int i, @RequestBody Employee employee){
          empService.updateNew(employee,i);
          return "Successfully update";
    }

    @DeleteMapping("delete/{ind}")
    public String delete(@PathVariable("ind") int indexNO){
        empService.deleteEmployee(indexNO);
        return "delete Successfully";
    }
}
