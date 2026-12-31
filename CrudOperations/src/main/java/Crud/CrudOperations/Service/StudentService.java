package Crud.CrudOperations.Service;

import org.springframework.stereotype.Component;
import Crud.CrudOperations.Entity.Student;
import Crud.CrudOperations.Repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentRequest) {
        
        Student studentResponse = studentRepository.save(studentRequest);
        return studentResponse;
    }

    public Student getStudentById(Long id) {

        Optional<Student> studentRes = studentRepository.findById(id);

        if (studentRes.isPresent()) {
            // System.out.println("Service: Student not found with ID: " + id);
            return studentRes.get();
        }
        return null;
    }

    public List<Student> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students;
    }

    public Student updateStudent(Long id, Student studentRequest){

        Optional<Student> existingStudent= studentRepository.findById(id);

        if(existingStudent.isEmpty()){
            return null;
        }
        Student updatedStudent = existingStudent.get();
        updatedStudent.setName(studentRequest.getName());
        updatedStudent.setEmail(studentRequest.getEmail());
        updatedStudent.setAge(studentRequest.getAge());
        updatedStudent.setRollno(studentRequest.getRollno());
        updatedStudent.setSubject(studentRequest.getSubject());
        return studentRepository.save(updatedStudent);
    }


    public boolean deleteStudent(Long id) {
        Optional<Student> existingStudent = studentRepository.findById(id);

        if (existingStudent.isPresent()) {
            studentRepository.delete(existingStudent.get());
            return true;
        }
        return false;
    }
    
}
