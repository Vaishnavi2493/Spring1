package Service;

public class DebitCardPayment implements IPayment
{
	@Override
	public void pay(double amount)
	{
		System.out.println("Payment via debitcard: " +amount);
	}

}
