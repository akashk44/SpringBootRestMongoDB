package in.akash.SpringBootRestMongoDB.api;

import in.akash.SpringBootRestMongoDB.entity.Employee;
import in.akash.SpringBootRestMongoDB.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    @Autowired
     EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id) {
        Optional<Employee> opt = employeeService.findEmployeeById(id);
        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get());
        }
        return ResponseEntity.status(404).body(null);
    }

    @PostMapping("/save")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        return ResponseEntity.ok(employeeService.save(employee));
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.fetchAll());
    }

    @DeleteMapping("/employee/{id}")
    public void deleteById(@PathVariable Integer id) {
        employeeService.deleteById(id);
    }

    @PutMapping("/employee/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Integer id, @RequestBody Employee employee) {
        if (employeeService.findEmployeeById(id).isPresent()) {
            employee.setEmployeeid(id);
            return ResponseEntity.ok(employeeService.save(employee));
        }
        return ResponseEntity.notFound().build();
    }

}
