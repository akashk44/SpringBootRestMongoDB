package in.akash.SpringBootRestMongoDB.repository;

import in.akash.SpringBootRestMongoDB.entity.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, Integer> {


}
