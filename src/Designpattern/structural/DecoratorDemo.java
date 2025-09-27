package structural;  

import java.util.Random;

interface Notifier {
    void send(String recipient, String message);
}

class BasicNotifier implements Notifier {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sent to " + recipient + ": " + message);
    }
}

abstract class NotifierDecorator implements Notifier {
    protected Notifier wrap;

    NotifierDecorator(Notifier wrap) {
        this.wrap = wrap;
    }

    @Override
    public void send(String recipient, String message) {
        wrap.send(recipient, message);
    }
}

class LoggingDecorator extends NotifierDecorator {
    LoggingDecorator(Notifier wrap) {
        super(wrap);
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("[Logging] About to send to " + recipient);
        wrap.send(recipient, message);
        System.out.println("[Logging] Finished sending to " + recipient);
    }
}

class RetryDecorator extends NotifierDecorator {
    private final int retries;

    RetryDecorator(Notifier wrap, int retries) {
        super(wrap);
        this.retries = retries;
    }

    @Override
    public void send(String recipient, String message) {
        Exception lastEx = null;
        for (int attempt = 1; attempt <= retries; attempt++) {
            try {
                System.out.println("[Retry] Attempt " + attempt + " to " + recipient);
                
                simulatePossibleFailure();
                wrap.send(recipient, message);
                return; 
            } catch (Exception ex) {
                lastEx = ex;
                System.out.println("[Retry] Attempt " + attempt + " failed: " + ex.getMessage());
                
            }
        }
        System.out.println("[Retry] All " + retries + " attempts failed for " + recipient);
        if (lastEx != null) {
            
            throw new RuntimeException("Delivery failed after retries", lastEx);
        } else {
            throw new RuntimeException("Delivery failed after retries");
        }
    }

   private void simulatePossibleFailure() {
        Random rnd = new Random();
       
        if (rnd.nextInt(100) < 30) {
            throw new RuntimeException("Transient failure");
        }
    }
}


public class DecoratorDemo {
    public static void main(String[] args) {
        
        Notifier base = new BasicNotifier();
        Notifier withLogging = new LoggingDecorator(base);
        Notifier withRetry = new RetryDecorator(withLogging, 3); 

       
        System.out.println("Running decorated notifier (Logging + Retry)...");
        try {
            withRetry.send("eve@example.com", "Hello with decorators!");
        } catch (RuntimeException ex) {
            System.out.println("Final failure: " + ex.getMessage());
        }
    }
}

