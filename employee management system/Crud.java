package crud_project;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class Crud {
	public static void insert(Connection con,Scanner scan) {
		try {
			System.out.println("Insert Records");
			System.out.println("Enter id");
			int id=scan.nextInt();
			System.out.println("enter name");
			String name=scan.next();
			System.out.println("enter contact number");
			String contact=scan.next();
			System.out.println("enter degree");
			String degree=scan.next();
			System.out.println("enter rating");
			String rating=scan.next();
			Statement stmt=con.createStatement();
			String query="Insert into emp(id,name,contact,degree,rating) values ("+id+",'"+name+"','"+contact+"','"+degree+"','"+rating+"')";
			int count=stmt.executeUpdate(query);
			if(count>0) {
				System.out.println("row inserted");
			}
			else {
				System.out.println("error happened");
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	} 
	public static void getUnique(Connection con,Scanner scan) {
		try {
			System.out.println("1.get by id\n2.get by name\n3.get by degree\n4.get by rating");
			System.out.println("enter ur choice");
			int choice=scan.nextInt();
			switch(choice) {
			case 1:
				System.out.println("enter id to get details");
				int id=scan.nextInt();
				String query="select * from emp where id="+id+"";
				Statement stmt=con.createStatement();
				ResultSet rs=stmt.executeQuery(query);
				System.out.println("------|--------|- --------------|--------|---------");
				System.out.println(" "+"id\tname\tcontact\t\tdegree\trating");
				System.out.println("------|--------|- --------------|--------|---------");
		        if(rs.next()) {
		        	int id1=rs.getInt(1);
		        	String name=rs.getString(2);
		        	String contact=rs.getString(3);
		            String degree=rs.getString(4);
		            String rating=rs.getString(5);
		            System.out.println(" "+id1+"\t"+name+"\t"+contact+"\t"+degree+"\t"+rating);
		            System.out.println("------|--------|- --------------|--------|---------");
		        }
		        else {
		        	System.out.println("invalid rows are u selected");
		     }
			case 2:
				System.out.println("enter name to get details");
				String name=scan.next();
				String query1="select * from emp where name='"+name+"'";
				Statement stmt1=con.createStatement();
				ResultSet rs1=stmt1.executeQuery(query1);
				System.out.println("------|--------|- --------------|--------|---------");
				System.out.println(" "+"id\tname\tcontact\t\tdegree\trating");
				System.out.println("------|--------|- --------------|--------|---------");
				if(rs1!=null) {
		        while(rs1.next()) {
		        	int id1=rs1.getInt(1);
		        	String name1=rs1.getString(2);
		        	String contact=rs1.getString(3);
		            String degree=rs1.getString(4);
		            String rating=rs1.getString(5);
		            System.out.println(" "+id1+"\t"+name+"\t"+contact+"\t"+degree+"\t"+rating);
		            System.out.println("------|--------|- --------------|--------|---------");
		        }}
		        else {
		        	System.out.println("invalid rows are u selected");
		     }
			case 3:
				System.out.println("enter degree to get details");
				String degree=scan.next();
				String query3="select * from emp where degree='"+degree+"'";
				Statement stmt3=con.createStatement();
				ResultSet rs3=stmt3.executeQuery(query3);
				System.out.println("------|--------|- --------------|--------|---------");
				System.out.println(" "+"id\tname\tcontact\t\tdegree\trating");
				System.out.println("------|--------|- --------------|--------|---------");
				if(rs3!=null) {
		        while(rs3.next()) {
		        	int id1=rs3.getInt(1);
		        	String name3=rs3.getString(2);
		        	String contact=rs3.getString(3);
		            String degree1=rs3.getString(4);
		            String rating=rs3.getString(5);
		            System.out.println(" "+id1+"\t"+name3+"\t"+contact+"\t"+degree1+"\t"+rating);
		            System.out.println("------|--------|- --------------|--------|---------");
		        }
				}
		        else {
		        	System.out.println("invalid rows are u selected");
		     }
		        default:
		        	System.out.println("invalid choice");
				
			}
				
			
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	public static void getAll(Connection con) {
		try {
			String query="select * from emp";
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery(query);
			System.out.println("------|--------|- --------------|--------|---------");
			System.out.println(" "+"id\tname\tcontact\t\tdegree\trating");
			System.out.println("------|--------|- --------------|--------|---------");
			if(rs!=null) {
				while(rs.next()) {
					int id1=rs.getInt(1);
		        	String name=rs.getString(2);
		        	String contact=rs.getString(3);
		            String degree=rs.getString(4);
		            String rating=rs.getString(5);
		            System.out.println(" "+id1+"\t"+name+"\t"+contact+"\t"+degree+"\t"+rating);
		            System.out.println("------|--------|- --------------|--------|---------");
				}
			}
			else {
				System.out.println("there is no row in this table");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
   public static void update(Connection con,Scanner scan) {
	   try {
		   System.out.println("enter id to change");
		   int id=scan.nextInt();
		   System.out.println("enter contact to change");
		   String contact=scan.next();
		   System.out.println("enter rating to change");
		   String rating=scan.next();
		   System.out.println("enter degree to change");
		   String degree=scan.next();
		   String query="update emp set contact='"+contact+"',degree='"+degree+"',rating='"+rating+"' where id="+id+"";
		   Statement stmt=con.createStatement();
		   int iscount=stmt.executeUpdate(query);
		   if(iscount>0) {
			   System.out.println("updated");
		   }
		   
	   }
	   catch(Exception e) {
		   e.printStackTrace();
	   }  
   }
   public static void delete(Connection con,Scanner scan) {
	   try {
		   System.out.println("enter id to delete");
		   int id=scan.nextInt();
		   String query="delete from emp where id='"+id+"'";
		   Statement stmt=con.createStatement();
		   int count=stmt.executeUpdate(query);
		   if(count>1) {
			   System.out.println("deleted");
		   }
		   
	   }
	   catch(Exception e) {
		   e.printStackTrace();
	   }
   }
   public static void exit(Connection con,Scanner scan) throws SQLException, InterruptedException {
	   con.close();
	   scan.close();
	   System.out.print("connections are closing");
	   for(int i=0;i<7;i++) {
		   Thread.sleep(1300);
		   System.out.print(" "+".");
	   }
	   System.out.println();
	   System.out.println("connections are closed successfully");
   }
   
}
