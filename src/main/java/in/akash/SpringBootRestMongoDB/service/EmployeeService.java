package in.akash.SpringBootRestMongoDB.service;

import in.akash.SpringBootRestMongoDB.entity.Employee;
import in.akash.SpringBootRestMongoDB.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    public Optional<Employee> findEmployeeById(Integer id) {
        return employeeRepository.findById(id);
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> fetchAll() {
        return employeeRepository.findAll();
    }

    public void deleteById(Integer id) {
        employeeRepository.deleteById(id);
    }

}
