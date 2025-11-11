package patron_factory;
public class WhatsappNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Enviando mensaje de WhatsApp: " + message);
    }
}
