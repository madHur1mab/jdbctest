package com;
import java.util.*;
import dao.*;
import exception.InvalidStudentDataException;
import model.Student;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentDAO student = new MySQL_Student_DAO();
		while(true) {
			System.out.println("\n1. Add Student");
			System.out.println("2. ViewStudent");
			System.out.println("3. Update Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.println("Enter choice: ");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				student.add_student();
				break;
			case 2:
				student.view_student();
				break;
			case 3:
				student.update_student();
				break;
			case 4:
				student.delete_student();
				break;
			case 5:
				break;
		}
	}
	}
}
