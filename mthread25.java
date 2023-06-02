import java.lang.*;
import java.io.*;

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
			for(int i=1; i<=26; i++)
			{
				System.out.println("\t\t"+(char)(i+96));
				sleep(2000);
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
			for(int i=1; i<=26; i++)
			{
				System.out.println("\t\t\t"+(char)(i+64));
				sleep(2000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class mthread25
{
	public static void main(String args[])
	{
		one o = new one();
		two t =  new two();
	}
}