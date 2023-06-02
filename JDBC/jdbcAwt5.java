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
	int rn,i;
	String sql;
	Label l1;
	TextField t1;
	Panel p;
	Button b1,b2,b3;

	public XYZ()
	{
		try
		{
			l1 = new Label("Enter the rollno: ");
			t1 = new TextField(30);

			p = new Panel();

			b1 = new Button("Delete");
			b2 = new Button("Display");
			b3 = new Button("Clear");

			add(p);

			p.add(l1);
			p.add(t1);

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
				rn = Integer.parseInt(t1.getText());
				sql = "delete * from tybbaca where rollno="+rn;
				stmt = con.createStatement();
				i = stmt.executeUpdate(sql);

				if(i>0)
				{
					System.out.println("\n\n Record deleted successfully...");
				}
				else
				{
					System.out.println("\n\n Record not deleted...");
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
					}while(rs.next());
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
		}
	}
}
class jdbcAwt5
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}