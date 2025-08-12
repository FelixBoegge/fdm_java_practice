package optionals;

import java.util.Optional;

public class Motherboard {
	private MemoryChip memChip;

	public Optional<MemoryChip> getMemChip() {
		return Optional.ofNullable(memChip);
	}

	public void setMemChip(MemoryChip memChip) {
		this.memChip = memChip;
	}
	
	
}
