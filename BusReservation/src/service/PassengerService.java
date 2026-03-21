package service;


	import dao.PassengerDAO;
	import model.Passenger;

	public class PassengerService {

	    PassengerDAO dao=new PassengerDAO();

	    public void addPassenger(Passenger p){

	        dao.addPassenger(p);
	    }
	}


