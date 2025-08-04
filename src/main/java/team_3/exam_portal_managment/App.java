package team_3.exam_portal_managment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


import team_3.utilities.MySqlConnection;

public class App implements examOperations 
{
    
	static Scanner sc = new Scanner(System.in);
	

	@Override
	public void addExamDetails() throws ClassNotFoundException, SQLException
	{
		Connection conn = MySqlConnection.getConnection();
		String sqlinsert = "insert into exam values(?,?,?,?,?)";
		System.out.println("connected\n");
		System.out.println("Enter the number of individuals\n");
		int n = sc.nextInt();
		for(int i = 1; i <= n; i++) 
		{
		System.out.println("Enter exam id\n");
	    int exid  =sc.nextInt();
	    System.out.println("Enter USN\n");
	    String usn =sc.next();
	    System.out.println("Enter java marks\n");
	    int java  =sc.nextInt();
	    System.out.println("Enter python marks\n");
	    int python  =sc.nextInt();
	    int total = java+python;
	    
	    PreparedStatement st= conn.prepareStatement(sqlinsert);
	    
	    st.setInt(1,exid);
	    st.setString(2, usn);
	    st.setInt(3,java);
	    st.setInt(4,python);
	    st.setFloat(5,total);
	    st.executeUpdate();
		}
	}

	@Override
	public void getResult() throws ClassNotFoundException, SQLException
	{
		Connection conn = MySqlConnection.getConnection();
		String sql = "select * from exam where usn=?";
		System.out.println("Enter the student usn\n");
		String usn = sc.next();
		PreparedStatement st = conn.prepareStatement(sql);
		st.setString(1,usn);
		ResultSet res=st.executeQuery();
		while(res.next()) {
			int exid = res.getInt(1);
			String usn1 = res.getString(2);
			int java = res.getInt(3);
			int python = res.getInt(4);
			int total = java+python;
			System.out.println("Exam id :" + exid +"\nUSN :"+usn1+ "\nJava :"+java+"\nPython :"+python+"\nTotal :"+total);
					
		}
		
	}

	
	@Override
	public void search(int exid) throws ClassNotFoundException, SQLException
	{
	    Connection conn = MySqlConnection.getConnection();
	    String sql = "select * from exam where ID = ?";
	    PreparedStatement st = conn.prepareStatement(sql);
	    st.setInt(1, exid);
	    ResultSet res = st.executeQuery();

	    boolean found = false;
	    while (res.next()) {
	        found = true;
	        int exid1 = res.getInt(1);
	        String usn = res.getString(2);
	        int java = res.getInt(3);
	        int python = res.getInt(4);
	        int total = java + python;

	        System.out.println("Exam id: " + exid1);
	        System.out.println("USN: " + usn);
	        System.out.println("Java: " + java);
	        System.out.println("Python: " + python);
	        System.out.println("Total: " + total);
	    }

	    if (!found) {
	        System.out.println("No record found for Exam ID: " + exid);
	    }
	}



	@Override
	public void deleteStd(int exid) throws ClassNotFoundException, SQLException 
	{
		Connection conn = MySqlConnection.getConnection();
	    String sql = "DELETE FROM exam WHERE ID = ?";
	    PreparedStatement st = conn.prepareStatement(sql);
	    st.setInt(1, exid);

	    int rowsAffected = st.executeUpdate();

	    if (rowsAffected > 0) {
	        System.out.println("Successfully deleted record with Exam ID: " + exid);
	    } else {
	        System.out.println("No record found with Exam ID: " + exid);
	    }
		
	}

	public void updateStd() throws ClassNotFoundException, SQLException
	{
	    Connection conn = MySqlConnection.getConnection();
	    String sql = "update exam set usn = ?, java = ?, python = ? where ID = ?";
	    System.out.println("Enter exam id to update:\n");
	    int exid = sc.nextInt();

	    System.out.println("Enter new USN:\n");
	    String usn = sc.next();

	    System.out.println("Enter new Java marks:\n");
	    int java = sc.nextInt();

	    System.out.println("Enter new Python marks:\n");
	    int python = sc.nextInt();
	    
	    

	    PreparedStatement st = conn.prepareStatement(sql);
	    st.setString(1, usn);
	    st.setInt(2, java);
	    st.setInt(3, python);
	    
	    st.setInt(4, exid);

	    int rowsAffected = st.executeUpdate();

	    if (rowsAffected > 0) {
	        System.out.println("Record updated successfully.");
	    } else {
	        System.out.println("No record found for Exam ID: " + exid);
	    }
	}

	
	
public static void main( String[] args ) throws ClassNotFoundException, SQLException
    
    {
        System.out.println("Welcome to Exam Portal Management System\n");
        App ex = new App();
        while(true) 
    	{
    		System.out.println("\n 1. Add Student details");
    		System.out.println("\n 2. Update Student details");
    		System.out.println("\n 3. Search Student details");
    		System.out.println("\n 4. Delete Student details");
    		System.out.println("\n 5. Display Student result");
    		System.out.println("\n 6. Exit Exam Portel");
    		System.out.println("\n  ENTER YOUR CHOICE");
    		int ch = sc.nextInt();
    		sc.nextLine();
    		switch(ch)
    		{
    		case 1 :
    		{
    			ex.addExamDetails();
    			break;
    		}
    		case 2:
    		{
    			ex.updateStd();
    			break;

    		 }
    	   case 3:
    	    {
    	  	    System.out.println("Enter the Student ID to search");
    		    int id = sc.nextInt();
    		    ex.search(id);
    	    }
    	   case 4:
    	    {
    		     System.out.println("Enter the Student ID to Delete");
    		     int id = sc.nextInt();   
    		     ex.deleteStd(id);
    		     break;
    		 
    	    }
    	   case 5:
   	        {
   		     ex.getResult();
   		     break;
   		 
   	         }
    	 case 6:
    	 {
    		 		System.exit(0);
    		 		break;
    	 }
    	 default :
    		 throw new IllegalArgumentException("Unexpected");
    	 }

    	}
    }
}
