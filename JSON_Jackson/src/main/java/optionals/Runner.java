package optionals;

import java.util.Optional;

public class Runner {

	public static void main(String[] args) {
		Computer computer = new Computer();
		Motherboard motherboard = new Motherboard();
		MemoryChip memChip = new MemoryChip();
		memChip.setData("This is important data.");
		motherboard.setMemChip(memChip);
//		computer.setMotherboard(motherboard);
		
//		computer.getMotherboard().getMemChip().accessData();
		
		
		Optional<Motherboard> optMotherboard = computer.getMotherboard();
//		if (optMotherboard.isPresent()) {
//			Motherboard mb = optMotherboard.get();
//			mb.getMemChip();
//		}
		optMotherboard.orElse(new Motherboard());
		
		computer.getMotherboard().orElse(new Motherboard()).getMemChip().orElse(new MemoryChip()).accessData();
		
		
		try {
			optMotherboard.orElseThrow(() -> new MotherboardException());
		} catch (MotherboardException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		computer.getMotherboard().ifPresent(mb -> mb.getMemChip().ifPresent(mem -> mem.accessData()));
		
	}

}
