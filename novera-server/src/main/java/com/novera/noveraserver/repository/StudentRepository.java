package com.novera.noveraserver.repository;

import com.novera.noveraserver.model.student.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>, JpaSpecificationExecutor<Student> {

}
/*
JpaSpecificationExecutor<T> is a Spring Data JPA interface that lets repositories execute dynamic queries and bulk
operations using the JPA Criteria API. Extending it alongside a repository interface (such as JpaRepository or
CrudRepository) adds support for Specification predicates without writing manual query methods for every filter
combination.
 */