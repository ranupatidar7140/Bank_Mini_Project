package Bank_Mini_project;

@SuppressWarnings("serial")
public class InsufficientFunds extends Exception{
	public InsufficientFunds(String message) {
		super(message);
	}

}
