package hcmute.edu.vn.web.Repository;

import hcmute.edu.vn.web.Entity.Manager;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ManagerRepository extends MongoRepository<Manager, String> {
    List<Manager> findByDepartment(String department);
}
