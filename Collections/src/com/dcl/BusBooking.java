package com.dcl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BusBooking {

	public static void main(String[] args) {

		ArrayList<Passenger> mysoreBus=new ArrayList<Passenger>();
		ArrayList<Passenger> tumkurBus=new ArrayList<Passenger>();
		ArrayList<Passenger> waitingList=new ArrayList<Passenger>();


		Passenger p1 = new Passenger(1, "Rahul", "Bangalore", "Mysore");
		Passenger p2 = new Passenger(2, "Priya", "Bangalore", "Mysore");
		Passenger p3 = new Passenger(3, "Kiran", "Bangalore", "Mysore");
		Passenger p4 = new Passenger(4, "Sneha", "Bangalore", "Mysore");

		Passenger p5 = new Passenger(5, "Arun", "Bangalore", "Tumkur");
		Passenger p6 = new Passenger(6, "Meena", "Bangalore", "Tumkur");
		Passenger p7 = new Passenger(7, "Vijay", "Bangalore", "Tumkur");
		
		Passenger p11 = new Passenger(7, "Vijay", "Bangalore", "Tumkur");

		Passenger p8 = new Passenger(8, "Ramesh", "Bangalore", "Mandya");
		Passenger p9 = new Passenger(9, "Divya", "Bangalore", "Hassan");
		Passenger p10 = new Passenger(10, "Ajay", "Bangalore", "Chikmagalur");

		List<Passenger> passengers=Arrays.asList(p1,p2,p3,p4,p5,p6,p7,p8,p9,p10, p11);

		for(Passenger p:passengers) {

			boolean status=Registration.register(p);

			if(status) {
				
				Ticket t=TicketGenerator.generateTicket(p);
				
				if(p.to.equalsIgnoreCase("mysore")) {
					mysoreBus.add(p);
					System.out.println(p.name+" boarded to Mysore bus");
					System.out.println(p.to.substring(0, 3).toUpperCase()+t.ticketId);
					System.out.println(t.price);
				}
				else if(p.to.equalsIgnoreCase("tumkur")) {
					tumkurBus.add(p);
					System.out.println(p.name+" boarded to Tumkur bus");
					System.out.println(p.to.substring(0, 3)+t.ticketId);
					System.out.println(t.price);
				}
				else {
					waitingList.add(p);
					System.out.println("Bus yet to come!");
				}
			}
			else {
				System.out.println("Passenger already boarded the bus!");
			}

		}
		System.out.println(TicketGenerator.tickets);
		System.out.println("Number of Passengers boarded to Mysore Bus:"+mysoreBus.size());
		System.out.println("Number of Passengers boarded to Tumkur Bus:"+tumkurBus.size());
	}
}
