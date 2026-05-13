package com.student.crud_opration.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.student.crud_opration.Entity.StudentEntity;

@Repository
public interface StudentRepositery extends JpaRepository<StudentEntity, Integer> {
    public Optional findByEmail(String email);
    public Optional findByPhone(Long phone);
    public List<Optional> findByName(String name);
}
