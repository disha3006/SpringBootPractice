package manytomany.reposits;

import manytomany.entities.Course;
import manytomany.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student, Long> {


}