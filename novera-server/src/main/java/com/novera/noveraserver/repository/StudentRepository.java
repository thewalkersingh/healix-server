package com.novera.noveraserver.repository;

import com.novera.noveraserver.common.enums.Gender;
import com.novera.noveraserver.model.student.Student;
import com.novera.noveraserver.model.student.StudentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	
	Page<Student> findByFirstName(String name, Pageable pageable);
	
	Page<Student> findByGender(Gender gender, Pageable pageable);
	
	@Query("SELECT s FROM Student s WHERE s.status = :status AND " +
				 "(LOWER(s.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
				 "LOWER(s.lastName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
				 "LOWER(s.email) LIKE LOWER(CONCAT('%', :search, '%')))")
	Page<Student> searchActiveStudents(@Param("status") StudentStatus status, @Param("search") String search,
		Pageable pageable);
	
}
/*
JpaSpecificationExecutor<T> is a Spring Data JPA interface that lets repositories execute dynamic queries and bulk
operations using the JPA Criteria API. Extending it alongside a repository interface (such as JpaRepository or
CrudRepository) adds support for Specification predicates without writing manual query methods for every filter
combination.
 */