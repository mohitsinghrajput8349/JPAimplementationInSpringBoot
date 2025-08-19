package com.msrcoding.testingspringboot.Repository;

import com.msrcoding.testingspringboot.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
