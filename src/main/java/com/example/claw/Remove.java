package com.example.claw;

//Remove is a Command object - it is used to remove a Block from the Plane
public class Remove extends Command {
	
	public static final int NUMBER_OF_ARGUMENTS = 1;

	@Override
	public Plane execute(Plane plane) {
		plane.removeBlock(arguments.get(CommandConstants.ARGUMENT_1_INDEX));
		return plane;		
	}

	@Override
	public int getNumberOfArguments() {
		return NUMBER_OF_ARGUMENTS;
	}
	
	@Override
	public String toString() {
		
		StringBuilder strb = new StringBuilder();
		
		strb.append(CommandConstants.REMOVE);
		
		for(int i = 0; i<arguments.size(); i++) {
			strb.append(" " + arguments.get(i));
		}
		strb.append("\r\n");
		return strb.toString();
		
	}

}
