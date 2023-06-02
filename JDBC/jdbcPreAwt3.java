import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class XYZ extends Frame implements ActionListener
{
	Connection con;
	PreparedStatement pstmt;
	ResultSet rs;
	Button b1,b2;
	Panel p;
	TextField t1,t2,t3;
	Label l1,l2,l3;
	int rn,i,mr;
	String nm;

	public XYZ()
	{
		p = new Panel();

		l1 = new Label("Enter roll number: ");
		l2 = new Label("Enter name: ");
		l3 = new Label("Enter Marks: ");

		t1 = new TextField(30);
		t2 = new TextField(30);
		t3 = new TextField(30);

		b1 = new Button("Insert");
		b2 = new Button("Clear");

		add(p);

		p.add(l1);
		p.add(t1);

		p.add(l2);
		p.add(t2);

		p.add(l3);
		p.add(t3);

		p.add(b1);
		p.add(b2);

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
		b2.addActionListener(this);
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob = ae.getSource();

		if(ob == b1)
		{
			try
			{
				pstmt = con.prepareStatement("insert into tybbaca(rollno,name,marks) values(?,?,?)");

				rn = Integer.parseInt(t1.getText());
				nm = t2.getText();
				mr = Integer.parseInt(t3.getText());

				pstmt.setInt(1,rn);
				pstmt.setString(2,nm);
				pstmt.setInt(3,mr);

				i = pstmt.executeUpdate();

				if(i>0)
				{
					System.out.println("\n\ndata inserted successfully\n\n");
				}
				else
				{
					System.out.println("\n\ndata not inserted\n\n");
				}

				pstmt = con.prepareStatement("select * from tybbaca");
				rs = pstmt.executeQuery();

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
		else if(ob == b2)
		{
			t1.setText("");
			t2.setText("");
			t3.setText("");
			t1.requestFocus();
		}
	}
}
class jdbcPreAwt3
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}