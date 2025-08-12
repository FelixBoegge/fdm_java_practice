
public class Trainer {
	private String name;
	private String subject;
	
	public Trainer(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String teachSubject() {
		return "teaching " + subject;
	}
	
	
}
