package patron_factory;
public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Enviando correo electrónico: " + message);
    }
}
