import java.io.*;
import java.lang.*;
import java.sql.*;

class XYZ
{
	Connection con;
	Statement stmt;
	ResultSet rs;
	String sql,nm;
	int rn,ch;

	public XYZ()
	{
		try
		{
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			con = DriverManager.getConnection("jdbc:ucanaccess://tybbacadb.accdb");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public void display()
	{
		try
		{
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("1.Display entire Record.");
			System.out.println("2.Display Records by roll number.");
			System.out.println("3.Display Records by name.");
			System.out.println("Select your choice : ");
			ch = Integer.parseInt(br.readLine());

			switch(ch)
			{
				case 1:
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
								System.out.println("No data found.");
							}
							break;

				case 2:
							System.out.print("Enter a roll number to search record : ");
							rn = Integer.parseInt(br.readLine());
							sql = "select * from tybbaca where rollno="+rn;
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
								System.out.println("No data found.");
							}
							break;

				case 3:
							System.out.print("Enter the name to search the record : ");
							nm = br.readLine();
							sql = "select * from tybbaca where name='"+nm+"'";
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
								System.out.println("No data found.");
							}
							break;

				default:
							System.out.println("Invalid choice.");

			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class jdbc5
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
		x.display();
	}
}