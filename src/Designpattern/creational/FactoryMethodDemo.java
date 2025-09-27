package creational;

enum Channel {
    EMAIL, SMS, PUSH
}

interface Notifier {
    void send(String recipient, String message);
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Email to " + recipient + ": " + message);
    }
}

class SmsNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS to " + recipient + ": " + message);
    }
}

class PushNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Push notification to " + recipient + ": " + message);
    }
}

abstract class NotifierFactory {
    abstract Notifier createNotifier(Channel channel);
}

class ConcreteNotifierFactory extends NotifierFactory {
    @Override
    Notifier createNotifier(Channel channel) {
        switch (channel) {
            case EMAIL:
                return new EmailNotifier();
            case SMS:
                return new SmsNotifier();
            case PUSH:
                return new PushNotifier();
            default:
                throw new IllegalArgumentException("Unsupported channel: " + channel);
        }
    }
}

public class FactoryMethodDemo {
    public static void main(String[] args) {
        ConcreteNotifierFactory factory = new ConcreteNotifierFactory();
        Channel[] channels = {Channel.EMAIL, Channel.SMS, Channel.PUSH};

        for (Channel ch : channels) {
            Notifier notifier = factory.createNotifier(ch);
            notifier.send("charlie@example.com", "Hello via " + ch.name().toLowerCase() + " channel!");
        }
    }
}
