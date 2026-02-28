package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MySQL_Student_DAO implements StudentDAO {
	@Override
	public void add_student() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student id");
		int id = sc.nextInt();
		System.out.println("Enter Student name");
		String name = sc.next();
		System.out.println("Enter Student email");
		String email = sc.next();
		System.out.println("Enter Student age");
		int age = sc.nextInt();
		System.out.println("Enter Student mobile_number");
		long mobile = sc.nextLong();
		String insert = "insert into student_management.student(Student_ID, Student_Name, Student_email, Student_age, Student_Mobile_number) values (?, ?, ?, ?, ?)";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(insert);
			System.out.println("Before setting values: " + ps);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, email);
			ps.setInt(4, age);
			ps.setLong(5, mobile);
			System.out.println("After setting values: " + ps);
			System.out.println("Platform created");
			int result = ps.executeUpdate();
			if(result != 0) {
				System.out.println("Data inserted successfully");
			}else {
				System.out.println("No data inserted");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void view_student() {
		String select = "select * from student_management.student";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/iem?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(select);
			ResultSet resultset = ps.executeQuery();

			while(resultset.next()) {
				System.out.println("Student id : " + resultset.getInt("Student_ID"));
				System.out.println("Student name : " + resultset.getString("Student_Name"));
				System.out.println("Student email : " + resultset.getString("Student_email"));
				System.out.println("Student age : " + resultset.getInt("Student_age"));
				System.out.println("Student mobile : " + resultset.getLong("Student_Mobile_Number"));
				
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void update_student() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student mobile number");
		long mobile = sc.nextLong();
		System.out.println("Enter Student email");
		String email = sc.next();
		String update = "UPDATE student_management.student SET Student_email = ? WHERE Student_Mobile_Number = ?";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/iem?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(update);
			ps.setString(1, email);
			ps.setLong(2, mobile);
			ps.executeUpdate();
			System.out.println("Email updated successfully");
		}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void delete_student() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student id");
		int id = sc.nextInt();
		String delete = "DELETE FROM student_management.student WHERE Student_ID =?";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/iem?user=root&password=root");
			System.out.println("Connection successfully");
			PreparedStatement ps = connection.prepareStatement(delete);
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Student deleted successfully");
		}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
