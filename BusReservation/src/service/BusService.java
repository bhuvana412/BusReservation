package service;


	import dao.BusDAO;

	public class BusService {

	    BusDAO dao=new BusDAO();

	    public void displayBus(){

	        dao.showBuses();
	    }
	}

