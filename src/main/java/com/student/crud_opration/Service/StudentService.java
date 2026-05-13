package com.student.crud_opration.Service;




import com.student.crud_opration.CrudOprationApplication;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.student.crud_opration.DTO.StudentDTO;
import com.student.crud_opration.Entity.StudentEntity;
import com.student.crud_opration.Repository.StudentRepositery;

@Service
public class StudentService {
	private final CrudOprationApplication crudOprationApplication;
	private final StudentRepositery studentRepositery;
	StudentService(StudentRepositery studentRepositery, CrudOprationApplication crudOprationApplication){
		this.studentRepositery=studentRepositery;
		this.crudOprationApplication = crudOprationApplication;
	}
	
	
	/**
	 * This method save Student in Data Base
	 * @param studentEntity
	 * @return
	 */
	public StudentEntity saveStudentService(StudentEntity studentEntity) {
		if(studentRepositery==null) {
			throw new NullPointerException("Student DTO is null please enter value");
		}
		studentRepositery.save(studentEntity);
		return studentEntity;
	}
	
	
	/**
	 * this method save Student list in Data Base
	 * @param studentList
	 */
	public void saveStudentListService(List<StudentEntity> studentList) {
		if(studentList.size()<=0) {
			throw new NullPointerException("Student DTO list is null please enter value");
		}
		for(StudentEntity slist:studentList) {
			studentRepositery.save(slist);
		}
	}
	
	public Optional deleteStudentByIdService(Integer id) {
		if(id==null) {
			throw new NullPointerException("id id null check please");
		}
	    Optional<StudentEntity> optional = studentRepositery.findById(id);
	    if (optional.isEmpty()) {
	        throw new RuntimeException("Student not found");
	    }
	    
	    studentRepositery.deleteById(id);
	    return optional;
	}
	
	public Optional<StudentEntity> selecteStudentById(Integer id) {
		System.out.println(id);
		Optional<StudentEntity> op=studentRepositery.findById(id);
		System.out.println(op);
		if(op==null) {
			throw new NullPointerException("Data is not present in DB inter Valid id");
		}
		return op;
	}
	
	public  List<StudentEntity> selectAllStudent() {
		List<StudentEntity> list=studentRepositery.findAll();
		if(list==null) {
			throw new NullPointerException("Data is not presetn in DB");
		}
		return list;
	}
	
	public Optional findStudentByEmail(String email) {
		if(email.isEmpty()) throw new NullPointerException("Email is null check email");
		 return studentRepositery.findByEmail(email);
	}
	
	public Optional findStudentByPhone(Long phone) {
		if(phone==0) throw new NullPointerException("Phone Number is null check phone");
		 return studentRepositery.findByPhone(phone);
	}
	
	public List<Optional> findStudentByName(String name){
		if(name.isEmpty()) throw new NullPointerException("Name is null check name");
		return studentRepositery.findByName(name);
	}

}
