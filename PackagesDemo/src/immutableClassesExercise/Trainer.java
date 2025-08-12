package immutableClassesExercise;

import java.util.ArrayList;

public class Trainer {
	
	// attributes
	private String name;
	private ArrayList<String> streamsTaught = new ArrayList<>();
	
	// constructor
	public Trainer(String name) {
		super();
		this.name = name;
	}

	// getters and setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	// methods
	public void addStream(String stream) {
		streamsTaught.add(stream);
	}
	
	public ArrayList<String> getAllStreams() {
		return this.streamsTaught;
	}

	
	@Override
	public String toString() {
		return "Trainer [name=" + name + ", streamsTaught=" + streamsTaught + "]";
	}
	
}
