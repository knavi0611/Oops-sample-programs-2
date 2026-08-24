package kkkk;


class work
{
	private int a=5;
	int b=7;
	
	void change()
	{
		System.out.println(a);
		System.out.println(b);
	}
	void need(int c)
	{
		a=c;
	}
}

public class encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		work vijay=new work();
		vijay.change();
		vijay.b=11;
		vijay.change();
		vijay.need(23);
		vijay.change();
		
		
	}

}
