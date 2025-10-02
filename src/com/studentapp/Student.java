package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentID;
	private List<String> courses;

	public Student(String name, int age, String studentID) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentID(studentID)) {
			this.name = name;
			this.age = age;
			this.studentID = studentID;
			courses = new ArrayList<String>(); // initialization of courses
		}
	}

	private boolean validateStudentID(String studentId) {
		String studentIdRegex = "S-\\d+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("invalid student ID");
		}

		return false;
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is Enrolled to " + course + " Successfully");

			} else {
				System.err.println("Already registered with " + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println("==============Student Information==============");
		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student ID: " + studentID);
		System.out.println("Enrolled for: " + courses);

	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentID=" + studentID + ", courses=" + courses + "]";
	}

	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid Age");
			return false;
		}

	}

	public boolean validateName(String name) {
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid name");
			return false;

		}
	}

	public boolean validateCourseName(String course) {

		if (course.equalsIgnoreCase("JAVA") || course.equalsIgnoreCase("CPP") || course.equalsIgnoreCase("Python")) {
			return true;
		} else {
			System.err.println("Invalid course");
			return false;

		}

	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentID() {
		return studentID;
	}

	public List<String> getCourses() {
		return courses;
	}

}
