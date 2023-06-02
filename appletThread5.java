import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletThread5 extends Applet implements ActionListener,Runnable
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
				//setVisible(true);
				//t.sleep(500);
										// To blink both the buttons
				//setVisible(false);
				//t.sleep(500);

				b1.setVisible(true);
				t.sleep(500);
										// To blink only start button
				b1.setVisible(false);
				t.sleep(500);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
