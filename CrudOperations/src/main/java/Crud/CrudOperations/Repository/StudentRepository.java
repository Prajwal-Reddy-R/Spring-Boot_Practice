package Crud.CrudOperations.Repository;

import org.springframework.stereotype.Component;
import Crud.CrudOperations.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

// @Component
public interface StudentRepository extends JpaRepository<Student, Long> {

   
            
        }









//  public Student saveStudent(Student studentRequest) {
        // Logic to save the student to the database
        
        // System.out.println("Repository: Saving student to the database: " );
        // Student s1= new Student();
        // s1.setId(1L);
        // s1.setName("Prajwal");
        // s1.setAge(21);
        // s1.setEmail("prajwal@example.com");
        // s1.setRollno(101);
        // s1.setSubject("Computer Science");
        // System.out.println("Repository: Student saved successfully: " );

        
            //     return studentRequest;
            // }
        