package com.studentapp;

public class Main {

	public static void main(String[] args) {

		System.out.println("***********Student Management System***************");

		Student s1;

		s1 = new Student("Kajal", 22, "S-1");
		
		s1.enrollCourse("java");
		s1.enrollCourse("python");
		
		
		System.out.println(s1);
		// s1.printStudentInfo();
		
		Student s2;
		s2= new Student("Abuzar", 25, "S-2");
		s2.enrollCourse("java");
		s2.enrollCourse("cpp");
		System.out.println(s2);
		
		Student s3;
		
		s3= new Student("jayesh", 26, "S-3");
		s3.enrollCourse("java");
		//System.out.println(s3);
		s3.printStudentInfo();
		
		

	}

}
