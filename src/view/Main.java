package view;

import java.util.ArrayList;
import java.util.List;
import model.EmailSender;
import model.MessageSender;
import model.NotificationService;
import model.SMSSender;
import model.WhatsAppSender;

public class Main {

	public static void main(String[] args) {

		MessageSender email = new EmailSender();
		MessageSender sms = new SMSSender();
		MessageSender whatsapp = new WhatsAppSender();

		List<MessageSender> activeSenders = new ArrayList<>();
		activeSenders.add(email);
		activeSenders.add(sms);
		activeSenders.add(whatsapp);

		NotificationService notificationService = new NotificationService(activeSenders);

		notificationService.notifyUser("Seu código de acesso é @eac82");
	}
}