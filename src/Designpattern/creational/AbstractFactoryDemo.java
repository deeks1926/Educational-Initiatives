package creational;

interface Notifier {
    void send(String recipient, String message);
}

interface TemplateResolver {
    String resolve(String templateName);
}

interface Logger {
    void log(String message);
}

// Web family
class WebEmailNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[Web] Email to " + recipient + ": " + message);
    }
}

class WebTemplateResolver implements TemplateResolver {
    @Override
    public String resolve(String templateName) {
        return "WebTemplate:" + templateName;
    }
}

class WebLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("[WebLogger] " + message);
    }
}

// Mobile family
class MobileEmailNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("[Mobile] Email to " + recipient + ": " + message);
    }
}

class MobileTemplateResolver implements TemplateResolver {
    @Override
    public String resolve(String templateName) {
        return "MobileTemplate:" + templateName;
    }
}

class MobileLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("[MobileLogger] " + message);
    }
}

// Abstract Factory
interface NotifierFactory {
    Notifier createNotifier();
    TemplateResolver createTemplateResolver();
    Logger createLogger();
}

// Web concrete factory
class WebFactory implements NotifierFactory {
    @Override
    public Notifier createNotifier() {
        return new WebEmailNotifier();
    }

    @Override
    public TemplateResolver createTemplateResolver() {
        return new WebTemplateResolver();
    }

    @Override
    public Logger createLogger() {
        return new WebLogger();
    }
}

// Mobile concrete factory
class MobileFactory implements NotifierFactory {
    @Override
    public Notifier createNotifier() {
        return new MobileEmailNotifier();
    }

    @Override
    public TemplateResolver createTemplateResolver() {
        return new MobileTemplateResolver();
    }

    @Override
    public Logger createLogger() {
        return new MobileLogger();
    }
}

public class AbstractFactoryDemo {
    static void runFactory(NotifierFactory factory) {
        Notifier notifier = factory.createNotifier();
        TemplateResolver resolver = factory.createTemplateResolver();
        Logger logger = factory.createLogger();

        String template = resolver.resolve("welcome");
        logger.log("Sending onboarding message");
        notifier.send("dana@example.com", template);
    }

    public static void main(String[] args) {
        System.out.println("Using WebFactory:");
        runFactory(new WebFactory());

        System.out.println("\nUsing MobileFactory:");
        runFactory(new MobileFactory());
    }
}
