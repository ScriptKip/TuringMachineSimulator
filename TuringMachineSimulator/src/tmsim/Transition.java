package tmsim;

public class Transition {
	private char readChar;
	private char writeChar;
	private int headMove;
	private int transitionID = 0;
	private State startState;
	private State endState;
	
	public Transition(State startState, State endState, char readChar, char writeChar, int headMove) {
		this.readChar = readChar;
		this.writeChar = writeChar;
		this.headMove = headMove;
		this.startState = startState;
		this.endState = endState;
		this.transitionID = transitionID++;
	}
	
	public int getNextHeadMovement() {
		return headMove;
	}
	
	public State getStartingState() {
		return startState;
	}
	
	public State getEndState() {
		return endState;
	}
	
	public char getReadChar() {
		return readChar;
	}
	
	public char getWriteChar() {
		return writeChar;
	}
	
	public String toString() {
		return this.readChar + " -> " + this.writeChar + ", " + (this.headMove == Tape.LEFT ? "L" : "R");
	}
}
