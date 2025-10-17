package tmsim;

import java.util.ArrayList;

public class Tape {
	public static char NOWRITE = '_';
	public static char NOOP = '_';
	public static int LEFT = 1;
	public static int RIGHT = 2;
	public static int NOMOVE = 3;
	
	private ArrayList<Character> theTape;
	private int tapeIndex = 0;
	
	public Tape() {
		theTape = new ArrayList<>();
	}
	
	public String toString() {
		String retStr = "Tape Contents:\n";
		for(int i = 0;i < theTape.size();i++) {
			retStr += theTape.get(i);
		}
		return retStr;
	}
	
	public void addChar(int index, char character) {
		theTape.add(index, character);
	}
	
	public void addChar(char character) {
		theTape.add(character);
	}
	
	public void updateChar(char character) {
		theTape.remove(tapeIndex);
		addChar(tapeIndex, character);
	}
	
	public char getChar() {
		return theTape.get(tapeIndex);
	}

	public void moveTapeHead(int nextHeadMovement) {
		if(nextHeadMovement == Tape.LEFT) {
			tapeIndex--;
			if(tapeIndex < 0) {
				tapeIndex = 0;
				theTape.add(tapeIndex, NOWRITE);
			}
		}
		else if (nextHeadMovement == Tape.RIGHT) {
			tapeIndex++;
			if(tapeIndex == theTape.size()) {
				theTape.add(tapeIndex, NOWRITE);
			}
		}
	}
}
