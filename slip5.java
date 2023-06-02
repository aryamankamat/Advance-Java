import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class slip5 extends Applet implements ActionListener, Runnable
{
	Button b1,b2;
	String s1,s2;
	Thread t;

	public void init()
	{
		b1 = new Button("OK");
		b2 = new Button("Cancle");
		t = new Thread(this);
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
			while(true)
			{
				s1 = b1.getLabel();
				s2 = b2.getLabel();

				b1.setLabel(s2);
				b2.setLabel(s1);
				t.sleep(1000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}