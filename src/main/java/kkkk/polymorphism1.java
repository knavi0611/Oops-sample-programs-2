package kkkk;

class calculator1{
	static void add(int a,int b) {
		System.out.println("Addition result = "+(a+b));
	}
	static void add(int a,int b,int c) {
		System.out.println("Sum = "+(a-b-c));
	}
}
public class polymorphism1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		calculator1 riya=new calculator1();
		riya.add(5,10);
		riya.add(5,10,15);
	}

}
