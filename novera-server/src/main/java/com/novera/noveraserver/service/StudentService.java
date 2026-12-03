package com.novera.noveraserver.service;

import com.novera.noveraserver.dto.student.StudentRequest;
import com.novera.noveraserver.dto.student.StudentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
	
	StudentResponse getById(Long id);
	
	StudentResponse create(StudentRequest request);
	
	StudentResponse update(Long id, StudentRequest request);
	
	void deactivate(Long id);
	
	List<StudentResponse> getAllStudents();
	
	Page<StudentResponse> getStudents(String search, Pageable pageable);
	
}