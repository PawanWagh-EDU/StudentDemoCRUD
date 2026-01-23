package com.example.demo;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import com.example.demo.service.StudentServiceImpl;

@SpringBootApplication
public class StudentDemoCrudApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext context =
				SpringApplication.run(StudentDemoCrudApplication.class, args);

	//Hello world
		StudentService es = context.getBean(StudentServiceImpl.class);

		Integer id;
		String name;
		String course;
		String div;
		Float marks;
		String teacherName;

		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("""
					1. Add
					2. Display
					3. Update
					4. Search
					5. Delete
					6. Exit
					""");

			int ch = sc.nextInt();

			switch (ch) {

			case 1:
				System.out.println("Enter Student Details");

				System.out.println("ID:");
				id = sc.nextInt();

				System.out.println("Name:");
				name = sc.next();

				System.out.println("Course:");
				course = sc.next();

				System.out.println("Div:");
				div = sc.next();

				System.out.println("Marks:");
				marks = sc.nextFloat();

				System.out.println("Teacher Name:");
				teacherName = sc.next();

				es.add(new Student(id, name, course, div, marks, teacherName));
				break;

			case 2:
				List<Student> student = es.display();
				if (student.isEmpty()) {
					System.out.println("No records found");
				} else {
					for (Student x : student) {
						System.out.println(x);
					}
				}
				break;

			case 3:
				System.out.println("Enter ID to update:");
				id = sc.nextInt();

				System.out.println("New Name:");
				name = sc.next();

				System.out.println("New Course:");
				course = sc.next();

				System.out.println("New Div:");
				div = sc.next();

				System.out.println("New Marks:");
				marks = sc.nextFloat();

				System.out.println("New Teacher Name:");
				teacherName = sc.next();

				es.update(new Student(id, name, course, div, marks, teacherName), id);
				System.out.println("Student updated successfully");
				break;

			case 4:
				System.out.println("""
						Search By:
						1. ID
						2. Student Name
						3. Teacher Name
						""");

				int searchChoice = sc.nextInt();
				boolean found = false;

				switch (searchChoice) {

				case 1:
					System.out.println("Enter ID:");
					id = sc.nextInt();
					for (Student s : es.display()) {
						if (s.getId().equals(id)) {
							System.out.println(s);
							found = true;
							break;
						}
					}
					break;

				case 2:
					System.out.println("Enter Student Name:");
					name = sc.next();
					for (Student s : es.display()) {
						if (s.getName().equalsIgnoreCase(name)) {
							System.out.println(s);
							found = true;
						}
					}
					break;

				case 3:
					System.out.println("Enter Teacher Name:");
					teacherName = sc.next();
					for (Student s : es.display()) {
						if (s.getTeacherName().equalsIgnoreCase(teacherName)) {
							System.out.println(s);
							found = true;
						}
					}
					break;

				default:
					System.out.println("Invalid search option");
				}

				if (!found) {
					System.out.println("Student not found");
				}
				break;

			case 5:
				System.out.println("Enter ID to delete:");
				id = sc.nextInt();

				Student deleted = es.delete(id);
				if (deleted != null) {
					System.out.println("Student deleted successfully");
				} else {
					System.out.println("Student not found");
				}
				break;

			case 6:
				sc.close();
				System.exit(0);

			default:
				System.out.println("Invalid choice");
			}
		}
	}
}
