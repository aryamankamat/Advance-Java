import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletThread4 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;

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
			while(true)
			{
				setBackground(Color.RED);
				t.sleep(2000);

				setBackground(Color.BLUE);
				t.sleep(2000);

				setBackground(Color.GREEN);
				t.sleep(2000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}