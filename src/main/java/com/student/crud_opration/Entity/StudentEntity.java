package com.student.crud_opration.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class StudentEntity {
	@Id
	private int id;
	private String name;
	private String email;
	private Long phone;
	private LocalDate dob;
	private String cours;
	private LocalDate purches;
	private LocalDate end;
	
}
