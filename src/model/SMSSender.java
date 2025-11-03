package model;

public class SMSSender implements MessageSender {

	@Override
	public void send(String message) {
		System.out.println(String.format("Nova SMS \n%s\n", message));
	}
}