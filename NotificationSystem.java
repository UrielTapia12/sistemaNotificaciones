sealed interface Notification permits EmailNotification, SmsNotification, PushNotification {
}

record EmailNotification(String email, String subject, String message) implements Notification {
    public EmailNotification {

        if (email == null || email.isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("El correo electronico es invalido (debe contener '@'): " + email);
        }
    }
}

record SmsNotification(String phoneNumber, String message) implements Notification {
    public SmsNotification {

        if (phoneNumber == null || phoneNumber.length() != 10) {
            throw new IllegalArgumentException("El numero de telefono debe tener exactamente 10 digitos.");
        }
    }
}

record PushNotification(String deviceToken, String message) implements Notification {
    public PushNotification {

        if (deviceToken == null || deviceToken.trim().isEmpty()) {
            throw new IllegalArgumentException("El token del dispositivo no puede estar vacio.");
        }
    }
}

public class NotificationSystem {

    public static void main(String[] args) {
        Notification[] notifications = new Notification[] {
            new EmailNotification("alumno1@universidad.com", "Calificaciones", "Ya estan listas tus notas"),
            new SmsNotification("5512345678", "Tu codigo de verificacion es 9988"),
            new PushNotification("tokenXYZ123", "Nueva publicacion en el foro"),
            new EmailNotification("alumno2@universidad.com", "Aviso", "Mañana no hay clases"),
            new EmailNotification("profesor@universidad.com", "Tarea", "Subir entregable antes de las 11"),
            new SmsNotification("5587654321", "Alerta de inicio de sesion"),
            new PushNotification("tokenABC789", "Alguien te envio un mensaje"),
            new EmailNotification("admin@universidad.com", "Pago", "Recordatorio de mensualidad")
        };

        int contadorCorreos = 0;
        int contadorSms = 0;
        int contadorPush = 0;

        for (Notification n : notifications) {
            
            switch (n) {
                case EmailNotification correo -> contadorCorreos++;
                case SmsNotification sms -> contadorSms++;
                case PushNotification push -> contadorPush++;
            }
        }

        int totalNotificaciones = contadorCorreos + contadorSms + contadorPush;


        System.out.println("========= RESUMEN =========");
        System.out.println("Correos enviados:  " + contadorCorreos);
        System.out.println("SMS enviados:      " + contadorSms);
        System.out.println("Push enviados:     " + contadorPush);
        System.out.println("Total:             " + totalNotificaciones);
    }
}
