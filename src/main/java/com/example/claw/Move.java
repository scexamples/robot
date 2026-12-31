package com.example.claw;

//Move is a Command object - it is used to remove a Block from its current slot and add it to another slot in the Plane
public class Move extends Command {
	
	public static final int NUMBER_OF_ARGUMENTS = 2;

	@Override
	public Plane execute(Plane plane) {
		plane.moveBlock(arguments.get(CommandConstants.ARGUMENT_1_INDEX), arguments.get(CommandConstants.ARGUMENT_2_INDEX));
		return plane;
	}

	@Override
	public int getNumberOfArguments() {
		return NUMBER_OF_ARGUMENTS;
	}

	@Override
	public String toString() {
		
		StringBuilder strb = new StringBuilder();
		
		strb.append(CommandConstants.MOVE);
		
		for(int i = 0; i<arguments.size(); i++) {
			strb.append(" " + arguments.get(i));
		}
		strb.append("\r\n");
		return strb.toString();
		
	}
}
