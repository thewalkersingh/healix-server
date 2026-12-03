package com.novera.noveraserver.controller;

import com.novera.noveraserver.dto.student.StudentRequest;
import com.novera.noveraserver.dto.student.StudentResponse;
import com.novera.noveraserver.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
	
	private final StudentService service;
	
	public StudentController(StudentService service) {
		this.service = service;
	}
	
	@GetMapping("/{id}")
	public StudentResponse get(@PathVariable Long id) {
		return service.getById(id);
	}
	
	@GetMapping("/all")
	public List<StudentResponse> getAll() {
		return service.getAllStudents();
	}
	
	@GetMapping("/search")
	public Page<StudentResponse> search(@RequestParam(required = false, defaultValue = "") String search,
		@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
		@RequestParam(defaultValue = "id,asc") String sort) {
		
		// Setting sort direction and property
		Sort.Direction direction = sort.endsWith(",desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
		String sortBy = sort.contains(",") ? sort.split(",")[0] : "id";
		Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
		// TODO: Understand how to use Pageable and Sort in Spring Data JPA to implement pagination and sorting for the
		//  search endpoint.
		return service.getStudents(search, pageable);
	}
	
	@PostMapping
	public StudentResponse create(@Valid @RequestBody StudentRequest request) {
		return service.create(request);
	}
	
	@DeleteMapping("/{id}")
	public void deactivate(@PathVariable Long id) {
		service.deactivate(id);
	}
	
	@PutMapping("/{id}")
	public StudentResponse update(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
		return service.update(id, request);
	}
	
}