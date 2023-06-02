import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class XYZ extends Frame implements ActionListener
{
	Connection con;
	Statement stmt;
	ResultSet rs;
	int rn,mr,i;
	String sql,nm;
	Label l1,l2,l3;
	TextField t1,t2,t3;
	Panel p;
	Button b1,b2,b3;

	public XYZ()
	{
		try
		{
			l1 = new Label("Enter the name: ");
			l2 = new Label("Enter the rollno: ");
			l3 = new Label("Enter the marks: ");

			t1 = new TextField(30);
			t2 = new TextField(30);
			t3 = new TextField(30);

			p = new Panel();

			b1 = new Button("Insert");
			b2 = new Button("Display");
			b3 = new Button("Clear");

			add(p);

			p.add(l1);
			p.add(t1);

			p.add(l2);
			p.add(t2);

			p.add(l3);
			p.add(t3);

			p.add(b1);
			p.add(b2);
			p.add(b3);

			setSize(500,500);
			setVisible(true);

			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			con = DriverManager.getConnection("jdbc:ucanaccess://tybbacadb.accdb");

			b1.addActionListener(this);
			b2.addActionListener(this);
			b3.addActionListener(this);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob = ae.getSource();

		if(ob == b1)
		{
			try
			{
				nm = t1.getText();
				rn = Integer.parseInt(t2.getText());
				mr = Integer.parseInt(t3.getText());
				sql = "Insert into tybbaca(rollno,name,marks) values("+rn+",'"+nm+"',"+mr+")";
				stmt = con.createStatement();
				i = stmt.executeUpdate(sql);

				if(i>0)
				{
					System.out.println("\n\nValues inserted...\n\n");
				}
				else
				{
					System.out.println("\n\nValues not inserted...\n\n");
				}
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
		else if(ob == b2)
		{
			try
			{
				sql = "select * from tybbaca";
				stmt = con.createStatement();
				rs = stmt.executeQuery(sql);

				if(rs.next())
				{
					System.out.println("ROLL \t NAME \t MARKS");

					do
					{
						System.out.println(rs.getInt("rollno")+"\t"+rs.getString("name")+"\t"+rs.getInt("marks"));
					}
					while(rs.next());
				}
				else
				{
					System.out.println("\n\nData not found...\n\n");
				}
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
		else if(ob == b3)
		{
			t1.setText("");
			t1.requestFocus();
			t2.setText("");
			t3.setText("");
		}
	}
}
class jdbcAwt4
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}