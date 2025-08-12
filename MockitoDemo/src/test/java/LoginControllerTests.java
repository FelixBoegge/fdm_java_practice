import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class LoginControllerTests {

	@Mock
	Validator mockValidator = mock(Validator.class);
	View mockView = mock(View.class);
	
//	@Test
//	public void handle_calls_validate_method_onValidator() {
//		// Arrange
//		//LoginController loginController = new LoginController(mockValidator);	// constructor injection
//		LoginController loginController = new LoginController(); 				// setter injection
//		loginController.setValidator(mockValidator);							// setter injection
//		// Act
//		loginController.handle();
//		// Assert/ Verify
//		verify(mockValidator).validate();
//	}
	
	@Test
	public void handle_calls_validate_method_onValiator_withInput_returned_byBiew() {
		// Arrange
		LoginController loginController = new LoginController(mockValidator, mockView);
		// Stubbing
		String input = "Anna";
		when(mockView.getInput()).thenReturn(input);

		// Act
		loginController.handle();
		
		// Assert/ Verify
		verify(mockValidator).validate(input);
	}
}
