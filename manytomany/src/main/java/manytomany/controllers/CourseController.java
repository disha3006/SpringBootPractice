package manytomany.controllers;

import manytomany.entities.Course;
import manytomany.entities.Student;
import manytomany.reposits.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("course")
public class CourseController {

    @Autowired
    private CourseRepo crRepo;

    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return crRepo.save(course);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return crRepo.findAll();
    }

    @GetMapping("/{mycourse_id}")
    public Course getCourseById(@PathVariable Long mycourse_id) {
        return crRepo.findById(mycourse_id).orElse(null);
    }

    @GetMapping("/{courseId}/students")
    public List<Student> getStudentsByCourseId(@PathVariable Long courseId) {
        Course course = crRepo.findById(courseId).orElse(null);
        if (course != null) {
            return course.getStudents();
        } else {
            return List.of();
        }
    }


    @DeleteMapping("/{mycourse_id}")
    public String deleteCourse(@PathVariable Long mycourse_id) {
        crRepo.deleteById(mycourse_id);
        return "Course deleted successfully!";
    }
}
