package dao;

 import java.sql.*;
	import model.Booking;

	public class BookingDAO {

	    public void bookTicket(Booking b){

	        try{

	            Connection con=DBConnection.getConnection();

	            String sql="INSERT INTO booking(bus_id,passenger_id,seat_no) VALUES(?,?,?)";

	            PreparedStatement ps=con.prepareStatement(sql);

	            ps.setInt(1,b.getBusId());
	            ps.setInt(2,b.getPassengerId());
	            ps.setInt(3,b.getSeatNo());

	            ps.executeUpdate();

	            System.out.println("Ticket Booked Successfully");

	        }catch(Exception e){
	            e.printStackTrace();
	        }
	    }
	}


