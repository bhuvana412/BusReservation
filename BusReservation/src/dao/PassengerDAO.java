package dao;

import java.sql.*;
import model.Passenger;

public class PassengerDAO {

    public void addPassenger(Passenger p){

        try{

            Connection con=DBConnection.getConnection();

            String sql="INSERT INTO passenger(name,age) VALUES(?,?)";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,p.getName());
            ps.setInt(2,p.getAge());

            ps.executeUpdate();

            System.out.println("Passenger Added Successfully");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
