package model;

public class WhatsAppSender implements MessageSender {

	@Override
	public void send(String message) {
		System.out.println(String.format("Nova mensagem WhatsApp \n%s\n", message));
	}
}