package com.example.product.controller;
import com.example.product.dto.DepartmentDTO;
import com.example.product.dto.ResponseDTO;
import com.example.product.model.Department;
import com.example.product.model.Employee;
import com.example.product.repo.EmployeeRepo;
import com.example.product.service.DepartmentService;
import com.example.product.service.EmployeeService;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController
{

  private final DepartmentService departmentService;

  public DepartmentController(DepartmentService departmentService){
      this.departmentService=departmentService;
  }

  //store the dept in DB
    @PostMapping("/storeDept")
    public ResponseEntity<ResponseDTO>storeDept(@RequestBody(required = true)DepartmentDTO departmentDTO)
    {
        return departmentService.saveDepartment(departmentDTO);
    }
}
