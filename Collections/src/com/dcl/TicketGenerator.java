package com.dcl;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class TicketGenerator {

	static Map<Integer, Ticket> tickets=new HashMap<Integer, Ticket>();
	public static Ticket generateTicket(Passenger p) {

		Ticket t=null;
		Random rd=new Random();
		Integer ticketId=rd.nextInt(100);
		if(p!=null) {

			
			//System.out.println(ticketId);
		//	Set<Integer> tIds=tickets.keySet();

				//	System.out.println("Hi Hello everyone");
				
				if(p.to.equalsIgnoreCase("Tumkur")) {
					t=new Ticket();
					t.ticketId=ticketId;
					t.passenger=p;
					
					t.price=99.0;
					tickets.put(ticketId, t);
					//System.out.println(t.price);
				}
				else if(p.to.equalsIgnoreCase("Mysore")) {
					t=new Ticket();
					t.ticketId=ticketId;
					t.passenger=p;
					
					t.price=199.0;
					tickets.put(ticketId, t);
					
					if(!tickets.containsKey(ticketId)) {
						
					}
				
				}
				else {
					System.out.println("No Tickets available");
				}
				
			}
		
		
				
		
		
		return t;
	}
}
