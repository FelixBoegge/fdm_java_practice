package optionals;

import java.util.Optional;

public class Computer {
	private Motherboard motherboard;

	public Optional<Motherboard> getMotherboard() {
//		if (motherboard != null)
//			return Optional.of(motherboard);
//		else
//			return Optional.empty();
		return Optional.ofNullable(motherboard);
	}

	public void setMotherboard(Motherboard motherboard) {
		this.motherboard = motherboard;
	}
	
	
}
