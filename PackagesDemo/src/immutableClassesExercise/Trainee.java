package immutableClassesExercise;

public class Trainee {

	// attributes
	private String name;
	private String steam;
	private int week;
	
	// constructor
	public Trainee(String name, String steam, int week) {
		super();
		this.name = name;
		this.steam = steam;
		this.week = week;
	}

	// getters and setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSteam() {
		return steam;
	}

	public void setSteam(String steam) {
		this.steam = steam;
	}

	public int getWeek() {
		return week;
	}

	public void setWeek(int week) {
		this.week = week;
	}
	

	@Override
	public String toString() {
		return "Trainee [name=" + name + ", steam=" + steam + ", week=" + week + "]";
	}
	
}
