import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class slip7 extends Applet implements ActionListener, Runnable
{
	Button b1,b2;
	String str = new String("Indira");
	Label l1;
	Thread t;

	public void init()
	{
		b1 = new Button("OK");
		b2 = new Button("Cancle");
		l1 = new Label(str);
		t = new Thread(this);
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
				str = str.substring(1)+str.charAt(0);
				l1.setText(""+str);
				t.sleep(100);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}