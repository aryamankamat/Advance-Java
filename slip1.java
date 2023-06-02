import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class slip1 extends Applet implements ActionListener, Runnable
{
	Label l1,l2;
	TextField t1,t2;
	Button b1,b2;
	int n=0, k=0;
	Thread t;

	public void init()
	{
		l1 = new Label("Enter the start number: ");
		l2 = new Label("Enter the last number: ");
		t1 = new TextField(30);
		t2 = new TextField(30);
		b1 = new Button("Start");
		b2 = new Button("Stop");
		t = new Thread(this);
	}
	public void start()
	{
		add(l1);
		add(t1);

		add(l2);
		add(t2);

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
			k = Integer.parseInt(t1.getText());
			n = Integer.parseInt(t2.getText());

			for(int i=k; i<=n; i++)
			{
				System.out.println(i);
				t.sleep(2000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}