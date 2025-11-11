package patron_factory;
public class Main {
    public static void main(String[] args) {
        Notification n1 = NotificationFactory.createNotification("email");
        n1.send("Bienvenido al sistema U Distrital, revisa tu bandeja de entrada.");

        Notification n2 = NotificationFactory.createNotification("sms");
        n2.send("Tu código de verificación es 1234 para el ingreso de la plataforma de la U Distrital.");

        Notification n3 = NotificationFactory.createNotification("whatsapp");
        n3.send("Hola, recuerda que la U Distrital tiene estos diferentes cursos electivos.");
    }
}
