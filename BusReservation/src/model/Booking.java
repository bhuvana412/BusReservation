package model;

public class Booking {
	

	    private int busId;
	    private int passengerId;
	    private int seatNo;

	    public Booking(int busId,int passengerId,int seatNo){
	        this.busId=busId;
	        this.passengerId=passengerId;
	        this.seatNo=seatNo;
	    }

	    public int getBusId(){
	        return busId;
	    }

	    public int getPassengerId(){
	        return passengerId;
	    }

	    public int getSeatNo(){
	        return seatNo;
	    }
	}


