package ui;

import java.util.Scanner;
import service.*;
import model.*;

public class Main {

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        BusService busService=new BusService();
        PassengerService passengerService=new PassengerService();
        BookingService bookingService=new BookingService();

        while(true){

            System.out.println("\n1.View Buses");
            System.out.println("2.Add Passenger");
            System.out.println("3.Book Ticket");
            System.out.println("4.Exit");

            int choice=sc.nextInt();

            switch(choice){

                case 1:
                    busService.displayBus();
                    break;

                case 2:

                    System.out.print("Enter Name: ");
                    String name=sc.next();

                    System.out.print("Enter Age: ");
                    int age=sc.nextInt();

                    Passenger p=new Passenger(name,age);

                    passengerService.addPassenger(p);

                    break;

                case 3:

                    System.out.print("Enter Bus ID: ");
                    int busId=sc.nextInt();

                    System.out.print("Enter Passenger ID: ");
                    int pid=sc.nextInt();

                    System.out.print("Enter Seat Number: ");
                    int seat=sc.nextInt();

                    Booking b=new Booking(busId,pid,seat);

                    bookingService.bookSeat(b);

                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}