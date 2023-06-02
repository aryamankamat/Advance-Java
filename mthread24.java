import java.io.*;
import java.lang.*;

class pos extends Thread
{
	public pos()
	{
		super();
		start();
	}
	public void run()
	{
		try
		{
			for(int i=-50; i<=50; i++)
			{
				if(i > 0)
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
class neg extends Thread
{
	public neg()
	{
		super();
		start();
	}
	public void run()
	{
		try
		{
			for(int i=-50; i<=50; i++)
			{
				if(i < 0)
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
class mthread24
{
	public static void main(String args[])
	{
		pos p = new pos();
		neg n = new neg();
	}
}