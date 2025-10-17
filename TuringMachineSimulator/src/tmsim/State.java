package tmsim;

import java.util.ArrayList;

public class State {
	private boolean isAccepting = false;
	private ArrayList<Transition> transitions;
	private int stateID;

	public ArrayList<Transition> getTransitions() {
		return transitions;
	}
	
	public void addTransition(Transition t) {
		transitions.add(t);
	}
	
	public int getStateID() {
		return stateID;
	}
	
	public boolean isAccepting() {
		return isAccepting;
	}
	
	public State(int stateID, boolean isAccepting) {
		this.stateID = stateID;
		this.isAccepting = isAccepting;
		this.transitions = new ArrayList<>();
	}
	
	public State(int stateID, boolean isAccepting, ArrayList<Transition> transitions) {
		this.stateID = stateID;
		this.transitions = transitions;
		this.isAccepting = isAccepting;
	}
	
	public String toString() {
		return this.stateID + " " + this.isAccepting;
	}
}
