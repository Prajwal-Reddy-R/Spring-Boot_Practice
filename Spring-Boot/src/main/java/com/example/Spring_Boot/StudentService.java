
package com.example.Spring_Boot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service 
public class StudentService {
    @Autowired 
    StudentRepo studentRepo;

    public Student add(Student student) {
        return studentRepo.save(student);
    }
    public List<Student> addmany(List<Student> student) {
        return studentRepo.saveAll(student);
    }

    public List<Student> fetch() {
        return studentRepo.findAll();
    }

    public Student fetchById(Integer id) {
        return studentRepo.findById(id).orElse(null);
    }

    public Student update(Integer id, Student student) {
        Student existingStudent = studentRepo.findById(id).orElse(null);
        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setAge(student.getAge());
            existingStudent.setBranch(student.getBranch());
            return studentRepo.save(existingStudent);
        }
        return null;
    }

    public void delete(Integer id) {
        studentRepo.deleteById(id);
    }
  

}
