package Service;

public class PaymentService
{
	
	
//	UPIPayment upi;
//	DebitCardPayment debit;
//	CreditCardPayment credit;
	////////////////////////////////
	IPayment payment;
	//////////////////////////////
//	PaymentService(IPayment payment)		
//	{
//	this.payment=payment;	
//	}
	///////////////////////////////
	
	public void setPayment(IPayment payment)
	{
		this.payment=payment;
	}
	
	/////////////////////////////////////
public void doPayment(double amount)
{
//upi.pay(amount);
//debit.pay(amount);
//credit.pay(amount);
	////////////////////////////////////////
payment.pay(amount);
System.out.println("Payment Completed...." +amount);
}


}
