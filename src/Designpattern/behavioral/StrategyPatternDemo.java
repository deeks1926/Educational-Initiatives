package behavioral;

import java.util.Map;

interface NotificationStrategy {
    String format(String message, Map<String, String> metadata);
    void send(String recipient, String formattedMessage);
}

class PlainTextStrategy implements NotificationStrategy {
    @Override
    public String format(String message, Map<String, String> metadata) {
        String ts = metadata.getOrDefault("timestamp", "");
        String priority = metadata.getOrDefault("priority", "normal");
        return String.format("[%s] (%s) %s", ts, priority, message);
    }

    @Override
    public void send(String recipient, String formattedMessage) {
        System.out.println("Sending plain text to " + recipient + ": " + formattedMessage);
    }
}

class HtmlStrategy implements NotificationStrategy {
    @Override
    public String format(String message, Map<String, String> metadata) {
        String ts = metadata.getOrDefault("timestamp", "");
        String priority = metadata.getOrDefault("priority", "normal");
        String body = message.replace("\n", "<br/>");
        return "<div><span>" + ts + "</span> <strong>" + priority + "</strong><div>" + body + "</div></div>";
    }

    @Override
    public void send(String recipient, String formattedMessage) {
        System.out.println("Sending HTML email to " + recipient + ":\n" + formattedMessage);
    }
}

class MarkdownStrategy implements NotificationStrategy {
    @Override
    public String format(String message, Map<String, String> metadata) {
        String ts = metadata.getOrDefault("timestamp", "");
        String priority = metadata.getOrDefault("priority", "normal");
        return "### " + ts + " | " + priority + "\n\n" + message;
    }

    @Override
    public void send(String recipient, String formattedMessage) {
        System.out.println("Sending Markdown notification to " + recipient + ":\n" + formattedMessage);
    }
}

class Notifier {
    private NotificationStrategy strategy;

    public Notifier(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void notify(String recipient, String message, Map<String, String> metadata) {
        String formatted = strategy.format(message, metadata);
        strategy.send(recipient, formatted);
    }
}

public class StrategyPatternDemo {
    public static void main(String[] args) {
        Map<String, String> metadata = Map.of("timestamp", "2025-09-27 12:34", "priority", "high");

        Notifier notifier = new Notifier(new PlainTextStrategy());
        notifier.notify("alice@example.com", "Your report is ready.", metadata);

        notifier.setStrategy(new HtmlStrategy());
        notifier.notify("alice@example.com", "Your report is ready.", metadata);

        notifier.setStrategy(new MarkdownStrategy());
        notifier.notify("alice@example.com", "Your report is ready.", metadata);
    }
}
