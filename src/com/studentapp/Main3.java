package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import javax.management.RuntimeErrorException;

public class Main3 {
	private static List<Student> StudentList;

	public static void main(String[] args) {

		System.out.println("***********Student Management System***************");
		 StudentList= new ArrayList<Student>();

			/*
			 * Student s1; s1 = new Student("Kajal", 22, "S-1"); s1.enrollCourse("java");
			 * s1.enrollCourse("python");
			 * 
			 * 
			 * 
			 * Student s2; s2= new Student("Abuzar", 25, "S-2"); s2.enrollCourse("java");
			 * s2.enrollCourse("cpp");
			 * 
			 * 
			 * Student s3; s3 = new Student("jayesh", 26, "S-3"); s3.enrollCourse("java");
			 * 
			 * StudentList.add(s1); StudentList.add(s2); StudentList.add(s3);
			 * 
			 * Student result= findStudentById("s-1"); System.out.println("Result  "+
			 * result); sortByName();
			 */
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter student name: ");
		String name= scanner.next();
		System.out.println("you entered " + name);
		
		System.out.println("Enter student age");
		int age = scanner.nextInt();
		System.out.println("Student age is "+ age);
		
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

