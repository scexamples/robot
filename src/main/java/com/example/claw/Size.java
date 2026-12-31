package com.example.claw;

// Size is a Command object - it specifies the maximum size of the Plane
public class Size extends Command {
	
	public static final int NUMBER_OF_ARGUMENTS = 1;

	@Override
	public Plane execute(Plane plane) {
		if(plane == null) {
			plane = new Plane(arguments.get(CommandConstants.ARGUMENT_1_INDEX));
		} else {
			plane.resize(arguments.get(CommandConstants.ARGUMENT_1_INDEX));
		}		
		return plane;		
	}

	public int getNumberOfArguments() {
		return NUMBER_OF_ARGUMENTS;
	}
	
	@Override
	public String toString() {
		
		StringBuilder strb = new StringBuilder();
		
		strb.append(CommandConstants.SIZE);
		
		for(int i = 0; i<arguments.size(); i++) {
			strb.append(" " + arguments.get(i));
		}
		strb.append("\r\n");
		return strb.toString();
		
	}

}
