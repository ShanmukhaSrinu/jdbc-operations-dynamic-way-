package studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class student {
	private static final String Driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/voting";
	private static final String username="root";
	private static final String password="root";
	private static Connection conn;
	private static PreparedStatement pmst;
	public static void main(String[] args) {
		
	int ch;
	do {
		
	partydetails();
	Scanner sc=new Scanner(System.in);
	ch=Integer.parseInt(sc.next());
		switch (ch) {
		case 1:
			insert();
		
			break;
		case 2:
			update();
			
			break;
		case 3:
			deletebypin();
			
			break;
		case 4:
			findbypin();
			
			break;
		case 5:
			findall();
			
			break;
		case 6:
			login();
			
			break;
		case 7:
			exit();
			
			break;
		default:
			System.out.println("Invalid option");
		}
		
	}
	while(ch>0);
		
	
}
	
	private static void login() {
		Scanner s=new Scanner(System.in);
		
		try {
			Class.forName(Driver);//load driver
			 conn=DriverManager.getConnection(url,username,password); // creating connection
			
			
			String sql="select * from register where email=? and password=?";
		 pmst=conn.prepareStatement(sql);// creating statement
		 System.out.println("enter your email");
		 pmst.setString(1, s.next());
		 System.out.println("enter your password");
		 pmst.setString(2, s.next());
	
		 
		ResultSet i=	pmst.executeQuery();// statement execution
		if(i.next()) {
			System.out.println("login success");
		}
		else {
			System.out.println("login failure");
		}
			conn.close(); // closing connection
			pmst.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
		
	

	private static void findall() {
		Scanner s=new Scanner(System.in);
		
		try {
			Class.forName(Driver);//load driver
			 conn=DriverManager.getConnection(url,username,password); // creating connection
			
			
			String sql="select * from register ";
		 pmst=conn.prepareStatement(sql);// creating statement
		 
	
		 
		ResultSet i=	pmst.executeQuery();// statement execution
		
		while(i.next()) {
			System.out.println("id :"+ i.getInt("id"));
			System.out.println("email :"+ i.getString("email"));
			System.out.println("password :"+ i.getString("password"));
			System.out.println("name :"+ i.getString("name"));
		}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
		
	

	private static void exit() {
		System.exit(0);
		System.out.println("program exit");
		
	}

	private static void findbypin() {
		Scanner s=new Scanner(System.in);
		
		try {
			Class.forName(Driver);//load driver
			 conn=DriverManager.getConnection(url,username,password); // creating connection
			
			
			String sql="select * from register where pin_number=? ";
		 pmst=conn.prepareStatement(sql);// creating statement
		 
			System.out.println("enter pin number");
			pmst.setInt(1, s.nextInt());
		 
		ResultSet i=pmst.executeQuery();// statement execution
	
		
		while(i.next()) {
			System.out.println("id :"+ i.getInt("id"));
			System.out.println("email :"+ i.getString("email"));
			System.out.println("password :"+ i.getString("password"));
			System.out.println("name :"+ i.getString("name"));
		}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	
		
	}

	private static void deletebypin() {
		
		try {
			Scanner s3=new Scanner(System.in);
			Class.forName(Driver);//load driver
			 conn=DriverManager.getConnection(url,username,password); // creating connection
			
			
			String sql="delete from register where pin_number=?";
		 pmst=conn.prepareStatement(sql);// creating statement
		 System.out.println("enter your pin number you want delete");
		 pmst.setInt(1, s3.nextInt());
	
		 
		int i=	pmst.executeUpdate(); // statement execution
		if(i>0) {
			System.out.println("data deleted");
		}
		else {
			System.out.println("data not deleted");
		}
			conn.close(); // closing connection
			pmst.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	
		
	}

	private static void update() {
		try {
			Scanner s1=new Scanner(System.in);

			Class.forName(Driver);//load driver
			 conn=DriverManager.getConnection(url,username,password); // creating connection

			String sql="update register set email=?,password=?,name=?  where pin_number=? ";
		 pmst=conn.prepareStatement(sql);// creating statement
		 System.out.println("enter new email");
		 pmst.setString(1, s1.next());
		 System.out.println("enter new password");
		 pmst.setString(2, s1.next());
		 System.out.println("enter  name");
		 pmst.setString(3, s1.next());
		 System.out.println("enter your pinnumber");
		 pmst.setInt(4, s1.nextInt());
		 
		int i=	pmst.executeUpdate();// statement execution
		if(i>0) {
			System.out.println("data updated");
		}
		else {
			System.out.println("data not updated");
		}
			conn.close(); // closing connection
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	private static void insert() {
		Scanner s=new Scanner(System.in);
		try {
			Class.forName(Driver);//load driver
			 conn=DriverManager.getConnection(url,username,password); // creating connection
			String sql="insert into register(pin_number,email,password,name) values (?,?,?,?)";
		 pmst=conn.prepareStatement(sql);// creating statement
		 System.out.println("enter your pin number");
		 pmst.setInt(1, s.nextInt());
		 System.out.println("enter your email");
		 pmst.setString(2, s.next());
		 System.out.println("enter your password");
		 pmst.setString(3, s.next());
		 System.out.println("enter your name");
		 pmst.setString(4, s.next());
		 
		int i=	pmst.executeUpdate();// statement execution
		if(i>0) {
			System.out.println("data inserted");
		}
		else {
			System.out.println("data is not inserted");
		}
			conn.close(); // closing connection
			pmst.close();
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		
	

	private static void  partydetails() {
		System.out.println("choose  the party you want");
		System.out.println("\t1.insert data");
		System.out.println("\t2.update data");
		System.out.println("\t3.delete data");
		System.out.println("\t4.find by pin");
		System.out.println("\t5.findall");
		System.out.println("\t6.login");
		System.out.println("\t7.EXIT");
		
	}
}