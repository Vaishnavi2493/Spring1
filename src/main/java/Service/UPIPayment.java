package Service;

public class UPIPayment implements IPayment
{
	@Override
	public void pay(double amount)
	{
		System.out.println("Payment via UPI: " +amount);
	}

}
