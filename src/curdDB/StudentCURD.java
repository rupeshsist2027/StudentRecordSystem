package curdDB;
import java.util.Scanner;
import java.sql.*;
public class StudentCURD {
    Connection con;
    Scanner sc=new Scanner(System.in);
    
    //Constructor connect-once
    StudentCURD(){
    	try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb","root","1234");
    		
    		
    	}
    	catch(Exception e) {
    		e.printStackTrace(); 
    		}
    }
  //create
    void addStudents() {
    	
    	try {
    		System.out.println("enter name");
    		String name=sc.nextLine();
    		System.out.println("enter age");
    		int age=sc.nextInt();
    		sc.nextLine();
    		System.out.println("enter course :");
    		String course=sc.nextLine();
    		
    		PreparedStatement pst=con.prepareStatement("INSERT INTO students(name,age,course) VALUES(?,?,?)");
    		pst.setString(1, name);
    		pst.setInt(2, age);
    		pst.setString(3, course);
    		pst.executeUpdate();
    		
    		System.out.println("Students Added Successfully");
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    //Read
    void viewStudents() {
    try {
    	Statement st=con.createStatement();
    	ResultSet rs=st.executeQuery(" SELECT * FROM students");
    	while(rs.next()) {
    		System.out.println(rs.getInt(1)+"|"+rs.getString(2)+"|"+rs.getInt(3)+"|"+rs.getString(4));
    	}
    }
    catch(Exception e) {
    	e.printStackTrace();
    	
    }
    }
    //Update
    void updateStudents() {
    	try {
    		System.out.println("enter student id to update");
    		int id=sc.nextInt();
    		sc.nextLine();
    		System.out.println("enter new course :");
    		String course=sc.nextLine();
    		
    		PreparedStatement pst=con.prepareStatement("UPDATE students SET course=? WHERE id=?");
    		pst.setString(1, course);
    		pst.setInt(2, id);
    		int rows=pst.executeUpdate();
    		if(rows>0) {
    			System.out.println("Students updated");
    		}
    		else {
    			System.out.println("Students Not Found");
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    //Delete
    void deleteStudents() {
    	try {
    		System.out.println("enter student id to delete");
    		int id=sc.nextInt();
    		PreparedStatement pst=con.prepareStatement("DELETE FROM students WHERE id=?");
    		pst.setInt(1, id);
    		int rows=pst.executeUpdate();
    		if(rows>0) {
    			System.out.println("Student deleted");
    		}
    		else {
    			System.out.println("Student not Found");
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    }
    public static void main(String[] args) {
    	StudentCURD curd=new StudentCURD();
    	Scanner sc=new Scanner(System.in);
    	
    	while(true) {
    		System.out.println("\n===Student Record Syatem===/");
    		System.out.println("1.Add Student");
    		System.out.println("2.View Student");
    		System.out.println("3.Update Student");
    		System.out.println("4.Delete Student");
    		System.out.println("5.Exit");
    		System.out.println("Choose:");
    		int choise=sc.nextInt();
    		sc.nextLine();
    		
    		switch(choise) {
    		case 1-> curd.addStudents();
    		case 2-> curd.viewStudents();
    		case 3-> curd.updateStudents();
    		case 4-> curd.deleteStudents();
    		case 5->{
    			System.out.println("Exiting....");
    			System.exit(0);
    		}
    		default -> System.out.println("Invalied choice!");
    		}
    	}
	}
}
