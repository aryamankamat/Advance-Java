import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;
import java.util.*;

public class appletThread15 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	Label l1,l2;
	int x=0;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
		l1 = new Label("Car-1");
		l2 = new Label("Car-2");
	}
	public void start()
	{

		add(b1);
		add(b2);

		add(l1);
		add(l2);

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
				if(x <= 500)
				{
					setBackground(Color.GREEN);
					x = x + 10;
					l1.setBounds(x,100,100,100);
					t.sleep(100);
					l2.setBounds(x,200,100,100);

					if(x == 500)
					{
						x = 0;
					}
				}
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}