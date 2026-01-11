package Bank_Mini_project;

@SuppressWarnings("serial")
public class LowBalanceException extends Exception{
	public LowBalanceException(String message) {
		super(message);
	}

}
