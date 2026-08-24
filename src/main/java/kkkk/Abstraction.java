package kkkk;

abstract class neela
{
	abstract void earn();
	abstract void work();
}

class company extends neela
{
	@Override
	void earn()
	{
		System.out.println("Earn money");
	}
	@Override
	void work()
	{
		System.out.println("Work hard");
	}
}

public class Abstraction {
	public static void main(String[] args)
	{
		company navi=new company();
		navi.earn();
		navi.work();
	}
}
