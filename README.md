The Claw
========

Design a controller program for a robotic grip that can take a program which moves blocks stacked in a series of slots.

The input is a file with one command per line.
The output is the state of the slots at the end with each line of output corresponding to a slot. (See example)

**Commands:**

  * size [n] - adjust the number of slots, resizing if necessary. Program must start with this to be valid.
  * add [slot] - add a block to the top of the specified slot
  * mv [slot1] [slot2] - moves the top block from slot1 to slot2
  * rm [slot] - removes the top block from the slot  

**Requirements:**  

  * Your program should *validate* all of the commands are syntactically valid *before* executing any of them. 
    * Keep in mind in your design that the number of commands available may grow significantly.  
  * Using the provided input and output files in the src/test/resources directory,  write unit tests to verify
  your program works.

**Example:**

![Animation](claw.gif)


**Input:**

    size 5
    add 1
    add 2
    add 3
    mv 1 3
    rm 2
    add 5
    add 1

**Output:**

    1: X
    2:
    3: XX
    4:
    5: X

