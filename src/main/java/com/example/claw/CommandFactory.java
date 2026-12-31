package com.example.claw;

// CommandFactory creates the Command object and adds parameters to it before returning it to the client  
public class CommandFactory {
    
    private static String[] tokens;
	
	public static Command getCommand(String commandString) {
		
		tokens = commandString.split(" ");
		Command command = null;
		
		// validate expected numeric elements of the command
		for(int i = 1; i<tokens.length; i++) {
			try{
				Integer.parseInt((tokens[i]));
			}catch(NumberFormatException nfe) {
		        throw new IllegalArgumentException();
		    }			
		}
		
		//create and return appropriate Command object
		switch (tokens[0]) {			
	        case CommandConstants.SIZE:
	        	if(tokens.length - 1 == Size.NUMBER_OF_ARGUMENTS) {
	        		command = addParameters(new Size());
	        	} else {
	        		throw new RuntimeException("Incorrect number of arguments for " + tokens[0] + " command");
	        	};
	            break;		        
	        case CommandConstants.ADD:	        	
	        	if(tokens.length - 1 == Add.NUMBER_OF_ARGUMENTS) {
	        		command = addParameters(new Add());
	        	} else {
	        		throw new RuntimeException("Incorrect number of arguments for " + tokens[0] + " command");
	        	};
	            break;
	        case CommandConstants.MOVE:
	        	if(tokens.length - 1 == Move.NUMBER_OF_ARGUMENTS) {
	        		command = addParameters(new Move());
	        	} else {
	        		throw new RuntimeException("Incorrect number of arguments for " + tokens[0] + " command");
	        	};
	            break;
	        case CommandConstants.REMOVE:
	        	if(tokens.length - 1 == Remove.NUMBER_OF_ARGUMENTS) {
	        		command = addParameters(new Remove());
	        	} else {
	        		throw new RuntimeException("Incorrect number of arguments for " + tokens[0] + " command");
	        	};
	            break;
	        default:
	        	throw new RuntimeException(tokens[0] + " command not valid");
	    }
		
		return command;
		
	}
	
	private static Command addParameters(Command command) {		
		for(int i = 1; i<tokens.length; i++) {
			command.addArgument(Integer.parseInt((tokens[i]))); 				
		} 
		return command;
	}	

}
