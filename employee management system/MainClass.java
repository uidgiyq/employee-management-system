package crud_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) throws ClassNotFoundException, SQLException,InterruptedException {
		Scanner scan =new Scanner(System.in);
		Class.forName("com.mysql.cj.jdbc.Driver");
		String name="root";
		String password="rootpassword";
		String dburl="jdbc:mysql://localhost:3306/deepak";
		Connection con =DriverManager.getConnection(dburl,name,password);
		if(con!=null) {
			System.out.println("connection created");
		}
		Crud c=new Crud();
		System.out.println("welcome to Employee table");
		while(true) {
			System.out.println("1.insert\n2.update\n3.delete\n4.get unique\n5.get All\n6.exit");
			System.out.println("enter ur choice");
			int choice=scan.nextInt();
			if(choice==6) {
				c.exit(con, scan);
				break;
			}
			
			switch(choice) {
			case 1:
				Crud.insert(con, scan);
				break;
			case 2:
				Crud.update(con, scan);
				break;
			case 3:
			    c.delete(con, scan);
			    break;
			case 4:
				c.getUnique(con, scan);
				break;
			case 5:
				c.getAll(con);
				break;
			default:
				System.out.println("invalid choice");
			}
		}
		
	}

}
