package com.sts.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sts.db.entity.Student;

@Repository
public interface StudentRepository  extends JpaRepository<Student, Integer>{

}
