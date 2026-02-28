package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import exception.InvalidStudentDataException;

public interface StudentDAO {
	void add_student() throws InvalidStudentDataException;
	void update_student();
	void view_student();
	void delete_student();
}
