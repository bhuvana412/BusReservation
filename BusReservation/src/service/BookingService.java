package service;



	import dao.BookingDAO;
	import model.Booking;

	public class BookingService {

	    BookingDAO dao=new BookingDAO();

	    public void bookSeat(Booking b){

	        dao.bookTicket(b);
	    }
	}


