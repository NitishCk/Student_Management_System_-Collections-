package project.studentmanagementcollections;

import java.util.*;

public class StudentManager {
	
	Map<Integer, Student> Students;
	
	public StudentManager(){
		this.Students = new HashMap<>();
	}
	
	// Method to Add New Student
	public void addNewStudent(int rollNumber, String name) {
		Student st = new Student(rollNumber, name);
		Students.put(rollNumber, st);
		System.out.println("Student Added Successfully..!!");
	}
	
	// Method to Search a Student by Roll Number
	public void searchStudent(int rollNumber) {
		Student st = Students.get(rollNumber);
		if(st != null) {
			st.displayStudentDetails();
		}
		else {
			System.out.println("Student Not Found...!!!");
		}
	}
	
	// Method to Update Courses and Grades
	public void updateStudentDetails(int rollNumber, String course, double grade) {
		Student st = Students.get(rollNumber);
		if(st != null) {
			st.addCourse(course);
			st.addGrades(course, grade);
			System.out.println("Students Details Updated Succesfully..!!");
		}
		else {
			System.out.println("Student Details Not Found...!!!");
		}
		
	}
	
	// Method to Delete a Student
	public void deleteStudent(int rollNumber) {
		if(Students.containsKey(rollNumber)) {
			Students.remove(rollNumber);
			System.out.print("Student Record Deleted Successfully..!!");
		}
		else {
			System.out.println("Student Not Found...!!!");
		}
	}
	
	// Method to List all Students
	public void listAllStudents() {
		if(Students.isEmpty()) {
			System.out.println("No Students to Display...!!!");
		}
		else {
			for(Student st : Students.values()) {
				st.displayStudentDetails();
				System.out.println("---------------------------------------------");
			}
		}
	}

	// Method to Check if Empty
	public boolean isEmpty() {
		return Students.isEmpty();
	}

}


