package com.example.claw;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class ClawApplication {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: claw <program>");
        } else {
        	try {
                System.out.println(new ClawApplication().run(args[0]));
            } catch (IOException e) {
                System.err.println("Error reading program file: " + e.getMessage());
            }
        }        
    }

    public String run(String file) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(file));
        
        Program program = new Program();
    	Plane plane = null;
        
        for(String cmd: lines) {
    		program.addCommand(CommandFactory.getCommand(cmd));
    	}

        plane = program.execute();
        
        return plane.toString();
    }

}
