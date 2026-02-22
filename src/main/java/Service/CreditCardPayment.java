package Service;

public class CreditCardPayment implements IPayment
{
  @Override
	public void pay(double amount)
	{
		System.out.println("Paymnet via CreditCard: " +amount);
	}
	

}
