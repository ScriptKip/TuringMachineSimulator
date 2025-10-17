package tmsim;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class TuringMachine {
	private Tape inputTape;
	private ArrayList<State> states;
	private ArrayList<Transition> transitions;
	private State currentState;
	
	public TuringMachine() {
		states = new ArrayList<>();
		transitions = new ArrayList<>();
		inputTape = new Tape();
	}
	
	public static void main(String args[]) {
		TuringMachine loader = new TuringMachine();
		loader.buildTMFromFile("TestTM");
		System.out.println(loader.run());
	}
	
	public void buildTMFromFile(String inputFileName) {
		File inFile = new File(inputFileName);
		boolean readingStates = true;
		try {
			Scanner fileReader = new Scanner(inFile);
			fileReader.nextLine(); //Clear out the header line
			while(fileReader.hasNextLine()){
				String input = fileReader.nextLine();
				if(input.charAt(0) == '#' && readingStates == true) {
					readingStates = false;
					continue;
				}
				Scanner inputLine = new Scanner(input);
				if(!readingStates && input.charAt(0) == '#') {
					input = fileReader.nextLine();
					inputLine = new Scanner(input);
					while(inputLine.hasNext()) {
						inputTape.addChar(inputLine.next().charAt(0));
					}
					break;
				}
				if(readingStates) {
					states.add(new State(inputLine.nextInt(), (inputLine.next().charAt(0) == 'N' ? false : true)));
				}
				else {
					State startState = states.get(inputLine.nextInt());
					transitions.add(new Transition(startState, states.get(inputLine.nextInt()), inputLine.next().charAt(0), inputLine.next().charAt(0), inputLine.nextInt()));
					//Every transition must be associated with the corresponding starting state
					startState.addTransition(transitions.get(transitions.size()-1));
				}
				inputLine.close();
			}
			currentState = states.get(0);
			fileReader.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String run() {
		String retStr = "";
		while(true) {
			//Break condition, check if the state is an accepting one.
			//If so, we're done.
			if(currentState.isAccepting()) {
				retStr = "A successful run was found following this path:\n" + retStr;
				break;
			}
			//Read the current character
			char currentOP = inputTape.getChar();
			//Transition to the next state 
			try {
				int oldState = currentState.getStateID();
				transition(currentOP);
				retStr += "Transitioning from state " + oldState + " to "+ currentState.getStateID() + " on character " + currentOP + "\n";
			} catch (Exception e) {
				e.printStackTrace();
				break;
			}
		}
		return retStr + inputTape.toString();
	}
	
	private void transition(char inputCharacter) throws Exception {
		Transition theTransition = null;
		for(Transition t: currentState.getTransitions()) {
			if(t.getReadChar() == inputCharacter) {
				theTransition = t;
			}
		}
		if(theTransition == null) {
			throw new Exception("There exists no transition for this state for the chracter: " + inputCharacter);
		}
		inputTape.updateChar(theTransition.getWriteChar());
		inputTape.moveTapeHead(theTransition.getNextHeadMovement());
		currentState = theTransition.getEndState();
	}
}
