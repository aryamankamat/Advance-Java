import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class XYZ extends Frame implements ActionListener
{
	Panel p;
	Button b1;
	Connection con;
	Statement stmt;
	ResultSet rs;
	String sql;

	public XYZ()
	{
		p = new Panel();
		b1 = new Button("Display");

		add(p);
		p.add(b1);

		setSize(500,500);
		setVisible(true);

		try
		{
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			con = DriverManager.getConnection("jdbc:ucanaccess://tybbacadb.accdb");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

		b1.addActionListener(this);
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob = ae.getSource();

		if(ob == b1)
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
					System.out.println("No data found...");
				}
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
	}
}
class jdbcAwt1
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}
