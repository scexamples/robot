package com.example.claw;

import java.util.UUID;

// The Block object can occupy a slot in the Plane
public class Block {
	
	private final UUID blockId;
	
	public Block() {
		blockId = UUID.randomUUID();
    }

	public UUID getBlockId() {
		return blockId;
	}
	
}
