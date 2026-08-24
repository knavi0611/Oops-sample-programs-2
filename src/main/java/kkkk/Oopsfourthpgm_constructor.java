package kkkk;

class classmate
{
	classmate(String studentId,String password)
	{
		System.out.println("Hi "+studentId);
	}
static void checkpaymentdetails() {
	System.out.println("Your payment got successfull");
}
}

public class Oopsfourthpgm_constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
classmate neela=new classmate("4390","1234");
neela.checkpaymentdetails();
classmate swetha=new classmate("1311","5678");
swetha.checkpaymentdetails();
	}

}
