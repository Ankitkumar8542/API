package com.student.crud_opration.Controller;

import com.student.crud_opration.CrudOprationApplication;

import com.student.crud_opration.Repository.StudentRepositery;
import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.student.crud_opration.DTO.StudentDTO;
import com.student.crud_opration.Entity.StudentEntity;
import com.student.crud_opration.Service.StudentService;
import com.student.crud_opration.Util.StudentUtil;

@RestController
@RequestMapping(value="/student")
public class StudentController {
	private final StudentRepositery studentRepositery;
	private final CrudOprationApplication crudOprationApplication;
	private final StudentService studentService;
	
	StudentController(StudentService studentService, CrudOprationApplication crudOprationApplication, StudentRepositery studentRepositery){
		this.studentService=studentService;
		this.crudOprationApplication = crudOprationApplication;
		this.studentRepositery = studentRepositery;
	}
	
	/**
	 * 
	 * @param studnetDTO
	 * @return
	 */
	
	@PostMapping(value="/saveStudent")
	public StudentEntity  saveStudent(@RequestBody StudentDTO studnetDTO) {
		StudentEntity se=new StudentUtil().convertDtoNiToEntoty(studnetDTO);
		System.out.println(studnetDTO);
		System.out.println(se);
		studentService.saveStudentService(se);
		return se;
		
	}
	/**
	 * 
	 * @param studentList
	 * @return
	 */
	
	@PostMapping(value="/saveMultipleStudent")
	public List<StudentEntity> saveMultipleStudent(@RequestBody List<StudentDTO>studentList){
		
		List<StudentEntity> studentEntity=new StudentUtil().convertDtoListInTOEntityList(studentList);
		studentService.saveStudentListService(studentEntity);
		
		return studentEntity;
		 
	}
	
	/**
	 * 
	 * @param id
	 * @return
	 */
	@DeleteMapping("/deleteStudentById/{id}")
	public Optional deleteStudentById(@PathVariable Integer id) {
	    Optional op = studentService.deleteStudentByIdService(id);
	    if (op!=null) {
//	        return ResponseEntity.ok("Student deleted successfully");
	    	return op;
	    }
//	    return ResponseEntity.status(404)
//	            .body("Student not found");
	    return op;
	}
	
	/**
	 *   
	 * @param id
	 * @return
	 */
	@PostMapping("/selectStudentById/{id}")
	public Optional<StudentEntity> selectStudentById(@PathVariable Integer id) {
		System.out.println(id);
		Optional<StudentEntity> op=studentService.selecteStudentById(id);
		System.out.println(op);
		return op;
	}
	
	/**
	 *  Select all Student 
	 * @return
	 */
	@GetMapping("selectAllStudent")
	public List<StudentEntity> selectAllStudent() {
		return studentService.selectAllStudent();
	}

	/**
	 * Find Student by Student Email
	 * @param email
	 * @return
	 */
	@GetMapping(value="/findStudentByEmail/{email}")
	public Optional findStudentByEmail(@PathVariable String email){
		 return studentService.findStudentByEmail(email);	
	}
	
	/**
	 * Find Student by Student Phone
	 * @param phone
	 * @return
	 */
	@GetMapping(value="/findStudentByPhone/{phone}")
	public Optional findStudentByPhone(@PathVariable Long phone){
		 return studentService.findStudentByPhone(phone);	
	}
	
	/**
	 *  Find Student by Student Name
	 * @param name
	 * @return
	 */
	@GetMapping(value="/findStudentByName/{name}")
	public List<Optional> findStudentByName(@PathVariable String name){
		 return studentService.findStudentByName(name);	
	}
}
