package com.pathVariable.pv.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pathVariable.pv.pojo.Student;
import com.pathVariable.pv.pojo.StudentErrorResponse;
import com.pathVariable.pv.pojo.StudentNotFoundException;



@RestController
@RequestMapping("/api")
class StudentController {
	 private List<Student> theStudents;

	    // constructor - initialize students once
	    public StudentController() {
	        theStudents = new ArrayList<>();
	        theStudents.add(new Student("bijay", "ghosh"));
	        theStudents.add(new Student("sneha", "baidya"));
	        theStudents.add(new Student("shreyasree", "das"));
	    }


	@GetMapping("/students")
	public List<Student> getStudents() {
		return theStudents;
	}

	@GetMapping("/students/{student_id}")
	public Student  getStudent(@PathVariable int student_id) {
		if(student_id> theStudents.size() || student_id < 0) {
			throw new StudentNotFoundException("student id not exist : " + student_id);
		}
		
		return theStudents.get(student_id);
	}
	
	@GetMapping("/")
	public String getHelloWorld() {
	    return "Hello  Bijay";
	}
	
	@ExceptionHandler
	public  ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc){
		StudentErrorResponse error= new StudentErrorResponse();
		error.setStatus(HttpStatus.NOT_FOUND.value());
		error.setMessage(exc.getMessage());
		error.setTimeStamp(System.currentTimeMillis());
		
		
		return new ResponseEntity<StudentErrorResponse>(error, HttpStatus.NOT_FOUND);
	}
	
	
//	add another exception handler ... to catch any exception(catch all)
	
	@ExceptionHandler
	public ResponseEntity<StudentErrorResponse> handleException(Exception exc){
		
		StudentErrorResponse error= new StudentErrorResponse();
		error.setStatus(HttpStatus.NOT_FOUND.value());
		error.setMessage(exc.getMessage());
		error.setTimeStamp(System.currentTimeMillis());
		
		
		return new ResponseEntity<StudentErrorResponse>(error, HttpStatus.OK);
	
		
	}
	
	
	
	
	
	
	
	
	
	
}
