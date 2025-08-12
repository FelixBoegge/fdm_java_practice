package com.fdmgroup.springdata.controller;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fdmgroup.springdata.model.Game;
import com.fdmgroup.springdata.service.GameService;

@SpringBootTest
@AutoConfigureMockMvc
class GameControllerTest {
	
	@Autowired GameController gameController;
	@Autowired MockMvc mockMvc;
	
	@MockBean GameService mockGameService;
	@MockBean Game mockGame;
	
	// Test if correct service is called for each request
	@Test
	void test_GETrequestToShowGames_callsListAllFromService() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/show-games"));
		verify(mockGameService).listAll();
	}
	
	@Test
	void test_POSTrequestToSubmitNewGame_callsAddGame() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.post("/submit-new-game").flashAttr("game", mockGame));
		verify(mockGameService).addGame(mockGame);
	}
	
	@Test
	void test_GETrequestToDeleteGame_callsDeleteGameWithCorrectID() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/delete-game").param("id", "234"));
		verify(mockGameService).deleteGame(234);
	}
	
	// Test if the correct page is displayed for a given request
	@Test
	void test_GETrequestToShowGames_displaysShowGamesPage() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/show-games"))
			.andExpect(MockMvcResultMatchers
					.view()
					.name("showGames"));
	}
	
	@Test
	void test_POSTrequestToHandleSubmitNewGame_RedirectsToShowGames_whenAddGameSavesGameSuccessfully() throws Exception {
		when(mockGameService.addGame(mockGame)).thenReturn(mockGame);
		mockMvc.perform(MockMvcRequestBuilders.post("/submit-new-game")
				.flashAttr("game", mockGame))
				.andExpect(MockMvcResultMatchers
						.view()
						.name("redirect:/show-games"));
	}
	
}
