package com.dcl;

import java.util.HashSet;
import java.util.Set;

public class Registration {

	static Set<Integer> registeredIds=new HashSet<Integer>();
	public static boolean register(Passenger p) {
		
		
		if(!registeredIds.contains(p.id)) {
			registeredIds.add(p.id);
			System.out.println("Dear "+p.name+", Your registration is successful!");
			return true;
		}
		else {
			System.out.println("Dear "+p.name+", You have already registered!");
			return false;
		}

	}
}
