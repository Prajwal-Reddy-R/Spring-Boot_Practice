package com.example.Spring_Boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/add")
    public Student add(@RequestBody Student student) {
        return studentService.add(student);
    }

    @PostMapping ("/addmany")
    public List<Student> addmany(@RequestBody List<Student> student) {
        return studentService.addmany(student);
    }

    @GetMapping("/fetch")
    public List<Student> fetch() {
        return studentService.fetch();
    }

    @GetMapping("/fetch/{id}")
    public Student fetchById(@PathVariable Integer id) {
        return studentService.fetchById(id);
    }

    @PutMapping ("/update/{id}")
    public Student update(@PathVariable Integer id, @RequestBody Student student) {
        return studentService.update(id, student);
    }

    @DeleteMapping ("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        Student existingStudent = studentService.fetchById(id);
        if (existingStudent != null) {
            studentService.delete(id);
            return "Student with ID " + id + " deleted successfully.";
        } else {
            return "Student with ID " + id + " not found.";
        }
    }

    // @DeleteMapping ("/delete/{id}")
    // public String delete(@PathVariable Integer id){
    //     if(studentrepo.existsById(id)){
    //         studentService.delete(id);
    //         return "Student with ID " + id + " deleted successfully.";
    //     } else {
    //         return "Student with ID " + id + " not found.";
    //     }
    }
