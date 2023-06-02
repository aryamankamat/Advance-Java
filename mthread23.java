import java.io.*;
import java.lang.*;

class one extends Thread
{
	public one()
	{
		super();
		start();
	}
	public void run()
	{
		try
		{
			for(int i=1; i<=20; i++)
			{
				if(i % 2 == 0)
				{
					System.out.println("\t\t"+i);
					sleep(2000);
				}
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class two extends Thread
{
	public two()
	{
		super();
		start();
	}
	public void run()
	{
		try
		{
			for(int i=1; i<=20; i++)
			{
				if(i % 2 != 0)
				{
					System.out.println("\t\t\t"+i);
					sleep(2000);
				}
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class mthread23
{
	public static void main(String args[])
	{
		one o = new one();
		two t = new two();
	}
}