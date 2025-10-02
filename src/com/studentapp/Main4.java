package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import javax.management.RuntimeErrorException;

public class Main4 {
	private static List<Student> StudentList;
	private static Scanner scanner;
	public static void main(String[] args) {

		System.out.println("***********Student Management System***************");
		StudentList = new ArrayList<Student>();
		scanner = new Scanner(System.in);
		while(true)
		{
			System.out.println("***********Student Management System***************");
		System.out.println("Select Option");
		System.out.println("1. Register student");
		System.out.println("2. Find Student by StudentID");
		System.out.println("3. List all students");
		System.out.println("4. List student info in sorted order");
		System.out.println("Exit");
		int option = scanner.nextInt();
		
		switch (option) {
		case 1:
			enrollStudent(scanner);
			break;

		case 2:
			findStudentById(scanner);
			break;

		case 3:
			printAllStudentData();
			break;

		case 4:
			sortByName();
			break;

		case 5:
			exit();
			break;

		default:
			System.out.println("Invalid option selected");
		}
		}
		
	}
	
	
	private static void exit() {
		System.exit(0);
		
	}


	private static void printAllStudentData() {
		if(StudentList.size()>0)
		{
		
		System.out.println("___________________________Print all student data___________________________");
		for (Student student : StudentList) {
			student.printStudentInfo();

		}
		System.out.println("___________________________***********************************___________________________");
		}else {
			System.err.println("no student fount");
		}
	}


	private static void findStudentById(Scanner scanner2) {
		Student studentFound = null;
		System.out.println("Enter Student ID");
		String studentId = scanner2.next();
		try {
			studentFound= StudentList.stream().filter(student-> student.getStudentID().equalsIgnoreCase(studentId)).findFirst()
		.orElseThrow(()-> new RuntimeException("No date found"));
		}
		catch (RuntimeException e)
		{
			System.err.println("Student with ID  "+ studentId +"  not found");
		}
	
		studentFound.printStudentInfo();
	}


	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter Student name");
		String studentName= scanner2.next();
		
		System.out.println("Enter Student Age");
		int studentAge= scanner2.nextInt();

		System.out.println("Enter Student Id");
		String studentId= scanner2.next();
		
		Student newStudent= new Student(studentName,studentAge, studentId);
		StudentList.add(newStudent);
		//System.out.println("Student added successfully");
		
		while(true) {
		System.out.println("Enter course to be enrolled... Type done to Exit");
		String courseName= scanner2.next();
		if(courseName.equalsIgnoreCase("done")) {
			break;
		}
		newStudent.enrollCourse(courseName);
		}
		
		newStudent.printStudentInfo();
	}


	private static void sortByName() {
		
		Comparator<Student> studentNameComparator = (o1,o2)->o1.getName().compareTo(o2.getName());
				
				/*
				 * new Comparator<Student>() {
				 * 
				 * @Override public int compare(Student o1, Student o2) { // TODO Auto-generated
				 * method stub return o1.getName().compareTo(o2.getName()); } };
				 */
		Collections.sort(StudentList, studentNameComparator);
		System.out.println(StudentList);
		
	}


	public static Student findStudentById(String StudentId)
	{
	Student result = null;
	
	try {
	result= StudentList.stream().filter(x-> x.getStudentID().equalsIgnoreCase(StudentId)).findFirst()
	.orElseThrow(()-> new RuntimeException("No date found"));
	}
	catch (RuntimeException e)
	{
		System.err.println("Student with ID  "+ StudentId +"  not found");
	}
	return result;
	
	
	}

}

