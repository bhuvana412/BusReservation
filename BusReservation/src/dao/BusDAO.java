package dao;



	import java.sql.*;

	public class BusDAO {

	    public void showBuses(){

	        try{

	            Connection con=DBConnection.getConnection();

	            Statement st=con.createStatement();

	            ResultSet rs=st.executeQuery("SELECT * FROM bus");

	            while(rs.next()){

	                System.out.println(
	                        rs.getInt("bus_id")+" "+
	                        rs.getString("bus_name")+" "+
	                        rs.getInt("total_seats"));

	            }

	        }catch(Exception e){
	            e.printStackTrace();
	        }
	    }
	}

