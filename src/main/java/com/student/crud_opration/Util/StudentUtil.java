package com.student.crud_opration.Util;

import java.util.ArrayList;
import java.util.List;

import com.student.crud_opration.DTO.StudentDTO;
import com.student.crud_opration.Entity.StudentEntity;

public class StudentUtil {
	public StudentEntity convertDtoNiToEntoty(StudentDTO studentdto) {
		StudentEntity se=new StudentEntity();
		se.setId(studentdto.getId());
		se.setName(studentdto.getName());
		se.setEmail(studentdto.getEmail());
		se.setPhone(studentdto.getPhone());
		se.setDob(studentdto.getDob());
		se.setCours(studentdto.getCours());
		se.setPurches(studentdto.getPurches());
		se.setEnd(studentdto.getEnd());
		
		
		return se;
	}
	
	public List<StudentEntity> convertDtoListInTOEntityList(List<StudentDTO> studentdtoList){
		
		List<StudentEntity>list=new ArrayList<>();
		for(StudentDTO sdto:studentdtoList) {
			StudentEntity se=new StudentEntity();
			se.setId(sdto.getId());
			se.setName(sdto.getName());
			se.setEmail(sdto.getEmail());
			se.setPhone(sdto.getPhone());
			se.setDob(sdto.getDob());
			se.setCours(sdto.getCours());
			se.setPurches(sdto.getPurches());
			se.setEnd(sdto.getEnd());
			
			list.add(se);
		}
		return list;
		
	}
}
