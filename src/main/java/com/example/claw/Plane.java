package com.example.claw;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/*
   A Plane is the two-dimensional surface on which the robotic claw arm operates.
   The Plane contains slots - the number of slots is specified by the "Size" command.
   Each slot can contain 0-n number of movable "Block" objects.
*/  
public class Plane {
	
	private List<Stack<Block>> slots;
	
	//maximum number of slots in the Plane
	private int maxSize;
	
	public Plane(int size) {		
		slots = new ArrayList<>();
		for(int i = 0; i<size; i++) {
			slots.add(new Stack<Block>());
		}
		maxSize = size;
	}

	public int getMaxSize() {
		return maxSize;
	}
	
	public void resize(int size) {
		
		if(size > maxSize) {
			for(int i = maxSize-1; i<size-1; i++) {
				slots.add(new Stack<Block>());
			}
		} else if (size < maxSize) {
			for(int i = size; i<maxSize; i++) {
				slots.remove(i);
			}
		}
		maxSize = size;	
	}

	public void addBlock(int slotNumber, Block block){
		
		if(slotNumber < 1 || slotNumber > maxSize) {
			throw new IllegalArgumentException();
		}
		
		slots.get(slotNumber-1).push(block);
	}
	
	public Block removeBlock(int slotNumber) {
		
		if(slotNumber < 1 || slotNumber > maxSize || slots.get(slotNumber-1).isEmpty()) {
			throw new IllegalArgumentException();
		}
		
		return slots.get(slotNumber-1).pop();
	}
	
	public void moveBlock(int fromSlotNumber, int toSlotNumber) {
		addBlock(toSlotNumber, removeBlock(fromSlotNumber));
	}

	@Override
	public String toString() {
	
		StringBuilder strb = new StringBuilder();
			
		for(int i = 0; i<slots.size(); i++) {
		//	strb.append(i+1 + ": " + xS(slots.get(i).size()) + "\r\n");
			strb.append(generateOutput(slots.get(i).size()));
			strb.append((i < slots.size()-1) ? "\n" : "");		
		}
		
		return strb.toString();
		
	}
	
//	private String xS(int index) {
	private String generateOutput(int index) {
		StringBuilder strb = new StringBuilder();
		for(int i = 0; i<index; i++) {
			strb.append("X");
		}
		
		return strb.toString();
	}
	
}

