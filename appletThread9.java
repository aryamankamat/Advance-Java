import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletThread9 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	TextArea ta;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
		ta = new TextArea(30,30);
	}
	public void start()
	{
		add(b1);
		add(b2);
		add(ta);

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
			for(int i=1; i<=20; i++)
			{
				ta.append("\n"+i);
				t.sleep(2000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}