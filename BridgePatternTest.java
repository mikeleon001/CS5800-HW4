import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BridgePatternTest {
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;
    
    @Before
    public void setUp() {
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }
    
    @Test
    public void testEmailChannelSendsNotification() {
        NotificationChannel email = new EmailChannel();
        email.sendNotification("Test message");
        
        String output = outputStream.toString();
        assertTrue(output.contains("[EMAIL]"));
        assertTrue(output.contains("Test message"));
    }
    
    @Test
    public void testSmsChannelSendsNotification() {
        NotificationChannel sms = new SmsChannel();
        sms.sendNotification("Test message");
        
        String output = outputStream.toString();
        assertTrue(output.contains("[SMS]"));
        assertTrue(output.contains("Test message"));
    }
    
    @Test
    public void testPushChannelSendsNotification() {
        NotificationChannel push = new PushChannel();
        push.sendNotification("Test message");
        
        String output = outputStream.toString();
        assertTrue(output.contains("[PUSH NOTIFICATION]"));
        assertTrue(output.contains("Test message"));
    }
    
    @Test
    public void testOnlinePaymentWithEmail() {
        PaymentNotification payment = new OnlinePaymentNotification(new EmailChannel());
        payment.notify(100.00);
        
        String output = outputStream.toString();
        assertTrue(output.contains("[EMAIL]"));
        assertTrue(output.contains("online payment"));
        assertTrue(output.contains("$100.0"));
    }
    
    @Test
    public void testOnlinePaymentWithSms() {
        PaymentNotification payment = new OnlinePaymentNotification(new SmsChannel());
        payment.notify(50.00);
        
        String output = outputStream.toString();
        assertTrue(output.contains("[SMS]"));
        assertTrue(output.contains("online payment"));
        assertTrue(output.contains("$50.0"));
    }
    
    @Test
    public void testCashOnDeliveryWithEmail() {
        PaymentNotification payment = new CashOnDeliveryNotification(new EmailChannel());
        payment.notify(75.00);
        
        String output = outputStream.toString();
        assertTrue("Output should contain [EMAIL]", output.contains("[EMAIL]"));
        assertTrue("Output should contain 'Cash on Delivery'", output.contains("Cash on Delivery"));
        assertTrue("Output should contain amount", output.contains("75") || output.contains("$75"));
    }
    
    @Test
    public void testBitcoinPaymentWithSms() {
        PaymentNotification payment = new BitcoinPaymentNotification(new SmsChannel());
        payment.notify(0.005);
        
        String output = outputStream.toString();
        assertTrue(output.contains("[SMS]"));
        assertTrue(output.contains("Bitcoin payment"));
        assertTrue(output.contains("0.005"));
    }
    
    @Test
    public void testBitcoinPaymentWithPush() {
        PaymentNotification payment = new BitcoinPaymentNotification(new PushChannel());
        payment.notify(0.01);
        
        String output = outputStream.toString();
        assertTrue(output.contains("[PUSH NOTIFICATION]"));
        assertTrue(output.contains("Bitcoin payment"));
    }
    
    public void tearDown() {
        System.setOut(originalOut);
    }
}