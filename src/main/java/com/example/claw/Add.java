package com.example.claw;

// Add is a Command object - it is used to add a Block to a slot in the Plane
public class Add extends Command {
	
	public static final int NUMBER_OF_ARGUMENTS = 1;

	@Override
	public Plane execute(Plane plane) {
		plane.addBlock(arguments.get(CommandConstants.ARGUMENT_1_INDEX), new Block());
		return plane;
	}

	public int getNumberOfArguments() {
		return NUMBER_OF_ARGUMENTS;
	}
	
	@Override
	public String toString() {
		
		StringBuilder strb = new StringBuilder();
		
		strb.append(CommandConstants.ADD);
		
		for(int i = 0; i<arguments.size(); i++) {
			strb.append(" " + arguments.get(i));
		}
		strb.append("\r\n");
		return strb.toString();
		
	}
	
}
