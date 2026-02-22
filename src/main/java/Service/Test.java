package Service;

public class Test
{
	public static void main(String args[])
	{
		UPIPayment upi=new UPIPayment();
//		PaymentService service=new PaymentService(upi);
//		
		CreditCardPayment credit=new CreditCardPayment();
//		PaymentService service=new PaymentService(credit);
		
		DebitCardPayment debit=new DebitCardPayment();
//		PaymentService service=new PaymentService(debit);
		//////////////////////////////////////////////
//		service.upi=new UPIPayment();
//		service.debit=new DebitCardPayment();
//		service.credit=new CreditCardPayment();
		/////////////////////////////////////////////////
//		service.payment=new UPIPayment();
//		service.payment=new CreditCardPayment();
//		service.payment=new DebitCardPayment();
		//////////////////////////////////////
		
		PaymentService service=new PaymentService();
		service.setPayment(upi);
		service.setPayment(credit);
		service.setPayment(debit);
		
		
		service.doPayment(50000);
	}

}
