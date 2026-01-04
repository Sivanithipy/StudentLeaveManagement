package com.example.studentleavemanagement.repository;

import com.example.studentleavemanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
