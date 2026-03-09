package project.studentmanagementcollections;

import java.util.*;

public class Student {
	
	private int rollNumber;
	private String name;
	private List<String> courses;
	private Map<String, Double> grades;
	
	public Student(int srollnumber, String sname){
		this.rollNumber = srollnumber;
		this.name = sname;
		this.courses = new ArrayList<>();
		this.grades = new TreeMap<>();
	}

	// Getters
	public int getRollNumber() {
		return rollNumber;
	}

	public String getName() {
		return name;
	}
	
	public List<String> getCourses() {
		return courses;
	}
	
	public Map<String, Double> getGrades() {
		return grades;
	}
	
	
	// Setters
	public void setRollNumber(int rollNumber) {
		this.rollNumber = rollNumber;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setCourses(List<String> courses) {
		this.courses = courses;
	}

	public void setGrades(Map<String, Double> grades) {
		this.grades = grades;
	}
	
	
	
	// Method to Display Student Details
	public void displayStudentDetails() {
		System.out.println("Roll Number : " + rollNumber);
		System.out.println("Student Name : " + name);
		System.out.println("Courses : " + courses);
		System.out.println("Grades : " + grades);
	}
	
	// Method to Add Course
	public void addCourse(String course) {
		courses.add(course);
	}
	
	//Method to Add Grades
	public void addGrades(String course, double grade) {
		grades.put(course, grade);
	}
	
}
