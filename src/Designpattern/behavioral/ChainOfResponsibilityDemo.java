package behavioral;

class NotificationEvent {
    String recipient;
    String message;
    boolean valid;
    boolean enriched;
    boolean delivered;

    NotificationEvent(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
        this.valid = false;
        this.enriched = false;
        this.delivered = false;
    }
}

abstract class NotificationHandler {
    protected NotificationHandler next;

    public NotificationHandler setNext(NotificationHandler next) {
        this.next = next;
        return next;
    }

    public void handle(NotificationEvent event) {
        if (canHandle(event)) {
            doHandle(event);
        }
        if (next != null) {
            next.handle(event);
        }
    }

    protected abstract boolean canHandle(NotificationEvent event);

    protected abstract void doHandle(NotificationEvent event);
}

class ValidationHandler extends NotificationHandler {
    @Override
    protected boolean canHandle(NotificationEvent event) {
        return true;
    }

    @Override
    protected void doHandle(NotificationEvent event) {
        if (event.recipient != null && !event.recipient.isEmpty() && event.message != null && !event.message.isEmpty()) {
            event.valid = true;
            System.out.println("Validation passed.");
        } else {
            throw new IllegalStateException("Invalid notification: missing recipient or message.");
        }
    }
}

class EnrichmentHandler extends NotificationHandler {
    @Override
    protected boolean canHandle(NotificationEvent event) {
        return event.valid;
    }

    @Override
    protected void doHandle(NotificationEvent event) {
        event.message = "[" + event.recipient + "] " + event.message + " (enriched)";
        event.enriched = true;
        System.out.println("Enrichment completed.");
    }
}

class DeliveryHandler extends NotificationHandler {
    @Override
    protected boolean canHandle(NotificationEvent event) {
        return event.valid && event.enriched;
    }

    @Override
    protected void doHandle(NotificationEvent event) {
        event.delivered = true;
        System.out.println("Delivered to " + event.recipient + ": " + event.message);
    }
}

public class ChainOfResponsibilityDemo {
    public static void main(String[] args) {
        NotificationEvent event = new NotificationEvent("bob@example.com", "Quarterly results are out.");

        ValidationHandler v = new ValidationHandler();
        EnrichmentHandler e = new EnrichmentHandler();
        DeliveryHandler d = new DeliveryHandler();

        v.setNext(e).setNext(d);
        v.handle(event);

        System.out.println("Event state -> valid: " + event.valid + ", enriched: " +
                event.enriched + ", delivered: " + event.delivered);
    }
}
