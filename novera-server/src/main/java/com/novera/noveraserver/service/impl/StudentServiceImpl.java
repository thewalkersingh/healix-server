package com.novera.noveraserver.service.impl;
import com.novera.noveraserver.common.enums.StudentStatus;
import com.novera.noveraserver.dto.student.StudentRequest;
import com.novera.noveraserver.dto.student.StudentResponse;
import com.novera.noveraserver.exception.ResourceNotFoundException;
import com.novera.noveraserver.mapper.StudentMapper;
import com.novera.noveraserver.model.Student;
import com.novera.noveraserver.repository.StudentRepository;
import com.novera.noveraserver.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class StudentServiceImpl implements StudentService {
	
	private final StudentRepository repository;
	
	public StudentServiceImpl(StudentRepository repository) {
		this.repository = repository;
	}
	
	@Override
	@Transactional(readOnly = true)
	public StudentResponse getById(Long id) {
		log.info("Getting student with id {}", id);
		return repository.findById(id)
							  .map(StudentMapper::toResponse)
							  .orElseThrow(() -> new ResourceNotFoundException("Student", id));
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<StudentResponse> getAllStudents() {
		List<Student> studentList = repository.findAll();
		List<StudentResponse> studentResponseList = new ArrayList<>();
		for (Student student : studentList) {
			StudentResponse response = StudentMapper.toResponse(student);
			studentResponseList.add(response);
		}
		log.info("Getting list of all students and the count is: {}", studentResponseList.size());
		return studentResponseList;
	}
	
	@Override
	@Transactional(readOnly = true)
	public Page<StudentResponse> getStudents(String search, Pageable pageable) {
		log.info("Getting students with search '{}' and pageable {}", search, pageable);
		
		String searchTerm = (search == null || search.isBlank()) ? "" : search;
		return repository.searchActiveStudents(StudentStatus.ACTIVE, searchTerm, pageable)
							  .map(StudentMapper::toResponse);
	}
	
	@Override
	@Transactional
	public StudentResponse create(StudentRequest request) {
		log.info("Creating student");
		Student saved = repository.saveAndFlush(StudentMapper.toEntity(request));
		return StudentMapper.toResponse(saved);
	}
	
	@Override
	@Transactional
	public StudentResponse update(Long id, StudentRequest request) {
		log.info("Updating student with id {}", id);
		Student student = findOrThrow(id);
		StudentMapper.apply(student, request);
		return StudentMapper.toResponse(repository.saveAndFlush(student));
	}
	
	/**
	 * Soft delete: the record is kept and marked INACTIVE.
	 */
	@Override
	@Transactional
	public void deactivate(Long id) {
		log.info("Deactivating student with id {}", id);
		Student student = findOrThrow(id);
		student.setStatus(StudentStatus.INACTIVE);
		repository.saveAndFlush(student);
	}
	
	/** Helper method to find a student by ID or throw a ResourceNotFoundException if not found. */
	private Student findOrThrow(Long id) {
		return repository.findById(id)
							  .orElseThrow(
								  () -> new ResourceNotFoundException("Student not found with ID: ", id));
	}
	
}