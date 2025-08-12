
public class LoginController {

	private Validator validator;
	private View view;

	// constructor
	public LoginController(Validator validator) {
		super();
		this.validator = validator;
	}

	public LoginController(Validator validator, View view) {
		super();
		this.validator = validator;
		this.view = view;
	}

	// no-argument constructor
	public LoginController() {
	}

	// setter and getter
	public Validator getValidator() {
		return validator;
	}

	public void setValidator(Validator validator) {
		this.validator = validator;
	}

	// mothods
	public void handle() {
		String input = view.getInput();
		validator.validate(input);
	}

}
