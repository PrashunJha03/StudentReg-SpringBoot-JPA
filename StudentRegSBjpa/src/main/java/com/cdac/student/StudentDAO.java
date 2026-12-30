package com.cdac.student;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
@Repository
public class StudentDAO {

	@Autowired
	private StudentRepository repository;
	
	public int insertStudent(Student s)
	{
		Student result = repository.save(s);
		
		if(result != null)
		{
			return 1;
		}
		
		return 0;
	}
	
	
	public List<Student> getAllStudents()
	{
		List<Student> students = repository.findAll();
		
		return students;
	}
	
	public Student getStudentById(int id)
	{
	    return repository.findById(id).orElse(null);
	}
	
}
