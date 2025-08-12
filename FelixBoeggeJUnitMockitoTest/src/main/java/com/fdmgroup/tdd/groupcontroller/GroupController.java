package com.fdmgroup.tdd.groupcontroller;

import java.util.Map;

public class GroupController implements GroupControllerService {
	
	private GroupControllerService groupControllerService;
	private DatabaseReader reader = new DatabaseReader();
	private DatabaseWriter writer = new DatabaseWriter();
	
	
	

	public GroupController(DatabaseReader reader, DatabaseWriter writer) {
		super();
		this.reader = reader;
		this.writer = writer;
	}

	@Override
	public Map<String, Trainee> getAllTrainees() {
		return reader.readGroup();
	}

	@Override
	public void addTrainee(Trainee trainee) {
		writer.addTrainee(trainee);
	}

	@Override
	public void removeTraineeByUsername(String traineeUsername) {
		writer.deleteTraineeByUsername(traineeUsername);
	}

}
