package model;

public class EmailSender implements MessageSender {

	@Override
	public void send(String message) {
		System.out.println(String.format("Novo e-mail \n%s\n", message));
	}
}