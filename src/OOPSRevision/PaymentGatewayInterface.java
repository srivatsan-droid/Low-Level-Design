package OOPSRevision;

interface Payment {
    void pay();
}
class UPIPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("Pay via UPI");
    }
    public void getPayment() {
        System.out.println("Payment Recieved via UPI");
    }
}
public class PaymentGatewayInterface {
    public static void main(String[] args) {
        UPIPayment obj = new UPIPayment();
        obj.getPayment();
        obj.pay();
    }
}
