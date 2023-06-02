import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletThread11 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	Label l1;
	String str = new String("Indira COllege");

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
		l1 = new Label(str);
	}
	public void start()
	{
		add(b1);
		add(b2);

		add(l1);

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
		else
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
				str = str.substring(1) + str.charAt(0);
				l1.setText(" "+str);
				t.sleep(500);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}