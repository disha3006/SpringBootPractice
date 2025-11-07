package manytomany.controllers;

import manytomany.entities.Course;
import manytomany.entities.Student;
import manytomany.reposits.CourseRepo;
import manytomany.reposits.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("student")
public class StudentController {

    @Autowired
    private StudentRepo stRepo;

    @Autowired
    private CourseRepo crRepo;


    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return stRepo.save(student);
    }

    @PostMapping("/course/{courseId}")
    public Student addStudentByCourseId(@PathVariable Long courseId, @RequestBody Student student) {
        Course course = crRepo.findById(courseId).orElse(null);

        if (course != null) {
            student.setCourses(List.of(course));
            return stRepo.save(student);
        } else {
            System.out.println("Course not found with ID");
            return null;
        }
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return stRepo.findAll();
    }

    @DeleteMapping("/stu_id")
    public String deleteStudent(@PathVariable Long stu_id){
        stRepo.deleteById(stu_id);
        return "Deleted!!";
    }

    @PutMapping("/{stu_id}")
    public Student updateStudent(@PathVariable Long stu_id, @RequestBody Student updatedStudent) {
        Student oldStudent = stRepo.findById(stu_id).orElse(null);

        if (oldStudent != null) {
            oldStudent.setStudent_name(updatedStudent.getStudent_name());
            return stRepo.save(oldStudent);
        }

        else {
            System.out.println("Student not found with ID:");
            return null;
        }
    }
}
