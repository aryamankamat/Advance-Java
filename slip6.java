import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class slip6 extends Applet implements ActionListener, Runnable
{
	Button b1,b2;
	Thread t;

	public void init()
	{
		b1 = new Button("Start");
		b2 = new Button("Stop");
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
				b1.setVisible(true);
				b2.setVisible(true);
				t.sleep(100);
				b2.setVisible(false);
				b1.setVisible(false);
				t.sleep(100);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}