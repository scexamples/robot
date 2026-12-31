package com.example.claw;

import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

public class ClawApplicationTest {

    private ClawApplication application;

    @Before
    public void before() {
        application = new ClawApplication();
    }

    @Test
    public void hasExpectedOutput() throws URISyntaxException, IOException {
        for (int i = 1; i <= 2; i++) {
            Path input = getTestResource("input" + i + ".txt");
            String expectedOutput = new String(Files.readAllBytes(getTestResource("output" + i + ".txt")));
            String appOutput = application.run(input.toString());            
            assertEquals(expectedOutput, appOutput);           
        }
    }

    private Path getTestResource(String filename) throws URISyntaxException {
        return Paths.get(getClass().getClassLoader().getResource(filename).toURI());
    }
       
    @Test(expected = IllegalArgumentException.class)
    public void exceptionExpectedIfMoveAttemptedFromEmptySlot() {
    	
    	Program program = new Program();
    	
   // 	Last cmd ("mv 2 4") should result in IllegalArgumentException since 'from' index (slot 2) does not have a Block
    	List<String> cmds = Arrays.asList("size 5", "add 1", "add 3", "add 3", "add 5", "mv 1 5", "mv 2 4");
    	     	
    	for(String cmd: cmds) {
    		program.addCommand(CommandFactory.getCommand(cmd));
    	}
    	
    	program.execute();
    	
    }   
    
    @Test(expected = RuntimeException.class)
    public void exceptionExpectedIfInvalidSequenceOfCommands() {
    	
    	Program program = new Program();
    	
   // 	Test case input does not include "size " as the first command -> should result in RuntimeException
    	List<String> cmds = Arrays.asList("add 1", "add 2", "add 3", "mv 1 3", "rm 2", "add 5", "add 1");
     	
    	for(String cmd: cmds) {
    		program.addCommand(CommandFactory.getCommand(cmd));
    	}
    	
    	program.execute();
    	
    }

}
