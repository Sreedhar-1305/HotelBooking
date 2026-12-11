package Kodnest.hotelbooking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Connection con=null;
        
        Scanner sc=new Scanner(System.in);
        String dpath="com.mysql.cj.jdbc.Driver";
        String url="jdbc:mysql://localhost:3306/kodnest?user=root & password=Venkata@1305";
        
        try {
        	Class.forName(dpath); // load the jdbc driver
        	con=DriverManager.getConnection(url); // build the connection btwn database and java program
        	raj: while(true) {
        		System.out.println("Enter your choice");
        		int choice=sc.nextInt();
        		switch(choice) {
        		case 1:{
        			String sql="insert into bookings values(?,?,?,?,?,?)";
        			PreparedStatement ps= con.prepareStatement(sql);//passing the values into sql database
        			System.out.print("Enter Booking ID: ");
        			int booking_id=sc.nextInt();
        			System.out.println();
        			
        			System.out.print("Enter Customer Name: ");
        			String customer_name=sc.next();
        			System.out.println();
        			sc.nextLine();
        			System.out.print("Enter Room Number: ");
        			int room_number=sc.nextInt();
        			System.out.println();
        			
        			System.out.print("Enter Room Type: ");
        			String room_type=sc.next();
        			System.out.println();
        			
        			System.out.print("Enter Number of Days: ");
        			int no_of_days=sc.nextInt();
        			System.out.println();
        			
        			System.out.print("Enter Total Amount: ");
        			double total_amount=sc.nextDouble();
        			System.out.println();
        			try(ps){
        			ps.setInt(1, booking_id);
        			ps.setString(2,customer_name);
        			ps.setInt(3,room_number);
        			ps.setString(4, room_type);
        		    ps.setInt(5, no_of_days);
        		    ps.setDouble(6, total_amount);
        		    if(ps.executeUpdate()==1) {
        		    	System.out.println("Booking inserted successfully!");
        		    }
        			}
        		    break;
        		}
        		case 2:{
        			String query = "SELECT * FROM bookings";

        		    PreparedStatement ps = con.prepareStatement(query);

        		    ResultSet rs = ps.executeQuery();

        		    System.out.println("===== ALL BOOKING DETAILS =====");

        		    while (rs.next()) {

        		        System.out.println("Booking ID: " +
        		                rs.getInt("booking_id"));

        		        System.out.println("Customer Name: " +
        		                rs.getString("customer_name"));

        		        System.out.println("Room Number: " +
        		                rs.getInt("room_number"));

        		        System.out.println("Room Type: " +
        		                rs.getString("room_type"));

        		        System.out.println("Number of Days: " +
        		                rs.getInt("no_of_days"));

        		        System.out.println("Total Amount: " +
        		                rs.getDouble("total_amount"));

        		        System.out.println("----------------------------");
        		    }

        		    rs.close();
        		    ps.close();
        			break;
        		}
        		case 3:{
        			System.out.println("Enter the record id searching for");
        			int id=sc.nextInt();
        			String query =
        			        "SELECT * FROM bookings WHERE booking_id = ?";

        			    PreparedStatement ps = con.prepareStatement(query);

        			    ps.setInt(1, id);

        			    ResultSet rs = ps.executeQuery();

        			    if (rs.next()) {

        			        System.out.println("Booking ID: " +
        			                rs.getInt("booking_id"));

        			        System.out.println("Customer Name: " +
        			                rs.getString("customer_name"));

        			        System.out.println("Room Number: " +
        			                rs.getInt("room_number"));

        			        System.out.println("Room Type: " +
        			                rs.getString("room_type"));

        			        System.out.println("Number of Days: " +
        			                rs.getInt("no_of_days"));

        			        System.out.println("Total Amount: " +
        			                rs.getDouble("total_amount"));

        			    } else {
        			        System.out.println("Booking ID Not Found!");
        			    }

        			    rs.close();
        			    ps.close();

        			break;
        		}
        		case 4:{
        			System.out.print("Enter Booking ID to update: ");
        		    int id = sc.nextInt();
        		    sc.nextLine();

        		    System.out.print("Enter New Customer Name: ");
        		    String name = sc.nextLine();

        		    System.out.print("Enter New Room Number: ");
        		    int roomNo = sc.nextInt();
        		    sc.nextLine();

        		    System.out.print("Enter New Room Type: ");
        		    String roomType = sc.nextLine();

        		    System.out.print("Enter New Number of Days: ");
        		    int days = sc.nextInt();

        		    System.out.print("Enter New Total Amount: ");
        		    double amount = sc.nextDouble();

        		    String query =
        		        "UPDATE bookings SET customer_name=?, room_number=?, " +
        		        "room_type=?, no_of_days=?, total_amount=? WHERE booking_id=?";

        		    PreparedStatement ps = con.prepareStatement(query);

        		    ps.setString(1, name);
        		    ps.setInt(2, roomNo);
        		    ps.setString(3, roomType);
        		    ps.setInt(4, days);
        		    ps.setDouble(5, amount);
        		    ps.setInt(6, id);

        		    int res = ps.executeUpdate();

        		    if (res > 0) {
        		        System.out.println("Booking Updated Successfully!");
        		    } else {
        		        System.out.println("Booking ID Not Found!");
        		    }

        		    ps.close();
        		break;
        		}
        		case 5:{
        			 System.out.print("Enter Booking ID to delete: ");
        			    int id = sc.nextInt();

        			    String query =
        			        "DELETE FROM bookings WHERE booking_id = ?";

        			    PreparedStatement ps = con.prepareStatement(query);

        			    ps.setInt(1, id);

        			    int res = ps.executeUpdate();

        			    if (res > 0) {
        			        System.out.println("Booking Deleted Successfully!");
        			    } else {
        			        System.out.println("Booking ID Not Found!");
        			    }

        			    ps.close();
        			    break;
        		}
        		
        		case 6:{
        			System.out.println("Thank You!");
        			break raj;
        		}  
        		default : System.out.println("Invalid Choice..........");
        		}//close switch
        	}//close while
        }
        
        
        catch(Exception e) {
        	e.printStackTrace();    
        }
        finally {
        	try {
        		    if(con!=null) con.close();
        			if(sc!=null) sc.close();
        	}
        	catch(Exception e) {
        		System.out.println(e);
//        		e.printStackTrace();
        	}
        }
    }
}
