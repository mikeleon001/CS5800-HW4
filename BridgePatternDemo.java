// Bridge Structural Design Pattern - Payment Notification System 


interface NotificationChannel {
    void sendNotification(String message);
}

class EmailChannel implements NotificationChannel {
    @Override
    public void sendNotification(String message) {
        System.out.println("[EMAIL] " + message);
    }
}

class SmsChannel implements NotificationChannel {
    @Override
    public void sendNotification(String message) {
        System.out.println("[SMS] " + message);
    }
}

class PushChannel implements NotificationChannel {
    @Override
    public void sendNotification(String message) {
        System.out.println("[PUSH NOTIFICATION] " + message);
    }
}


abstract class PaymentNotification {
    protected NotificationChannel channel;
    
    public PaymentNotification(NotificationChannel channel) {
        this.channel = channel;
    }
    
    public abstract void notify(double amount);
}

class OnlinePaymentNotification extends PaymentNotification {
    public OnlinePaymentNotification(NotificationChannel channel) {
        super(channel);
    }
    
    @Override
    public void notify(double amount) {
        String message = "Your online payment of $" + amount + " has been processed successfully.";
        channel.sendNotification(message);
    }
}

class CashOnDeliveryNotification extends PaymentNotification {
    public CashOnDeliveryNotification(NotificationChannel channel) {
        super(channel);
    }
    
    @Override
    public void notify(double amount) {
        String message = "Cash on Delivery order confirmed. Amount to pay: $ " + amount;
        channel.sendNotification(message);
    }
}

class BitcoinPaymentNotification extends PaymentNotification {
    public BitcoinPaymentNotification(NotificationChannel channel) {
        super(channel);
    }
    
    @Override
    public void notify(double amount) {
        String message = "Your Bitcoin payment of $" + amount + " has been confirmed on the blockchain.";
        channel.sendNotification(message);
    }
}


public class BridgePatternDemo {
    public static void main(String[] args) {
        System.out.println("=== E-Commerce Payment Notification System ===\n");
        
        System.out.println("--- Part 1: Basic Scenarios ---");
        
        PaymentNotification onlineEmail = new OnlinePaymentNotification(new EmailChannel());
        onlineEmail.notify(124.87);
        
        PaymentNotification onlineSms = new OnlinePaymentNotification(new SmsChannel());
        onlineSms.notify(37.50);
        
        PaymentNotification cashEmail = new CashOnDeliveryNotification(new EmailChannel());
        cashEmail.notify(92.00);

        PaymentNotification cashSms = new CashOnDeliveryNotification(new SmsChannel());
        cashSms.notify(112.73);
        

        System.out.println("\n--- Part 2: Bitcoin Payment Scenarios ---");
        
        PaymentNotification bitcoinEmail = new BitcoinPaymentNotification(new EmailChannel());
        bitcoinEmail.notify(0.0023);
        
        // Scenario 6: Bitcoin payment with SMS
        PaymentNotification bitcoinSms = new BitcoinPaymentNotification(new SmsChannel());
        bitcoinSms.notify(0.0051);
        

        System.out.println("\n--- Part 3: Push Channel Scenarios ---");
        
        PaymentNotification onlinePush = new OnlinePaymentNotification(new PushChannel());
        onlinePush.notify(198.29);
        
        PaymentNotification bitcoinPush = new BitcoinPaymentNotification(new PushChannel());
        bitcoinPush.notify(0.0078);
    }
}
