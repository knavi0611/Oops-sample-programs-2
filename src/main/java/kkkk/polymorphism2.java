package kkkk;

import org.openqa.selenium.By;

class calculator2{
	static void add(int a,int b) {
		System.out.println("Addition result = "+(a+b));
	}
	static void add(int a,int b,int c) {
		System.out.println("Sum = "+(a+b+c));
	}
}
class navi extends calculator2{
	static void display() {
		
	System.out.println("result displayed");
}

	public static Object findElement(By id) {
		// TODO Auto-generated method stub
		return null;
	}
}
public class polymorphism2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
navi s=new navi();
s.add(5, 10);
s.display();
	}
}

