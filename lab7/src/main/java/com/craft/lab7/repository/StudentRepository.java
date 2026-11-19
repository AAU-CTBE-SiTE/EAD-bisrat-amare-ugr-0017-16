
package com.craft.lab7.repository;

import com.craft.lab7.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
