package com.example.claw;

import java.util.ArrayList;
import java.util.List;

public abstract class Command {
	
	public List<Integer> arguments = new ArrayList<>();
	
	public abstract Plane execute(Plane plane);
	
	public abstract int getNumberOfArguments();
	
	public void addArgument(int argument) {
		arguments.add(argument);
	}
	
	public int getArgument(int index) {
		
		if(index > arguments.size()) {
			throw new IllegalArgumentException();
		}
		return arguments.get(index);
		
	}
		
}
