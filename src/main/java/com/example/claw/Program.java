package com.example.claw;

import java.util.LinkedList;
import java.util.Queue;

// Program object maintains a list of commands and executes them
public class Program {
	
	Queue<Command> commands = new LinkedList<>();
	
	public void addCommand(Command command) {		
		commands.add(command);		
	}
	
	public Plane execute() {
		
		Plane plane = null;
		
		if(isValid()) {
			while (!commands.isEmpty()) {
				plane = commands.remove().execute(plane);            
	        }
		} else {
			throw new RuntimeException("Program is not valid");
		}	
		
		return plane;
		
	}
	
	//confirm that the first command is "Size"
	private boolean isValid() {		
		return commands.peek().getClass().getSimpleName().equalsIgnoreCase("Size");			
	}
	
	@Override
	public String toString() {
		
		StringBuilder strb = new StringBuilder();
		
		for(Command c: commands) {
			strb.append(c.toString());
		}
		
		return strb.toString();
		
	}
}
