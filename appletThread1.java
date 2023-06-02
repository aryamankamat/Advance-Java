import java.io.*;
import java.lang.*;;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletThread1 extends Applet implements ActionListener, Runnable
{
	Button b1, b2;
	Thread t;
	int i=0;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
	}
	public void start()
	{
		add(b1);
		add(b2);
		setSize(500,500);
		setVisible(true);

		b1.addActionListener(this);
		b2.addActionListener(this);
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob = ae.getSource();

		if(ob == b1)
		{
			t.start();
		}
		else if(ob == b2)
		{
			t.stop();
		}
	}
	public void run()
	{
		try
		{
			for(i=1; i<=20; i++)
			{
				System.out.println("\t\t"+i);
				t.sleep(2000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}