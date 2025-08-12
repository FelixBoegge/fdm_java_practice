package com.fdmgroup.springdata.service;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.fdmgroup.springdata.model.Game;
import com.fdmgroup.springdata.repository.GameRepository;

@SpringBootTest
class GameServiceTest {

	@Autowired GameService gameService;

	// dependencies - all mocks
	@MockBean GameRepository mockGameRepo;
	@MockBean Game mockGame1;
	@MockBean List<Game> mockGameList;

	@Test
	void test_listAll_callFindAllFromGameRepo_whenCalled() {
		gameService.listAll();
		verify(mockGameRepo).findAll();
	}

	@Test
	void test_addGame_callsSaveFromGameRepoPassingInName_whenGameDoesntExistInDB() {
		when(mockGame1.getId()).thenReturn(1);
		when(mockGameRepo.existsById(1)).thenReturn(false);
		gameService.addGame(mockGame1);
		verify(mockGameRepo).save(mockGame1);	
	}

	@Test
	void test_addGame_doesNotCallSaveFromGameRepo_whenGameExistsInDB() {
		when(mockGame1.getId()).thenReturn(1);
		when(mockGameRepo.existsById(1)).thenReturn(true);
		gameService.addGame(mockGame1);
		verify(mockGameRepo, never()).save(mockGame1);
	}

}
