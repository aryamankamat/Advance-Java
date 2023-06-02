import java.io.*;
import java.lang.*;
import java.sql.*;

class XYZ
{
	Connection con;
	PreparedStatement pstmt;
	ResultSet rs;
	int rn,i;
	String nm;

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
	public void update()
	{
		try
		{
			pstmt = con.prepareStatement("update tybbaca set name=? where rollno=?");

			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.print("Enter the roll number = ");
			rn = Integer.parseInt(br.readLine());
			System.out.println("Enter the new name = ");
			nm = br.readLine();

			pstmt.setString(1,nm);
			pstmt.setInt(2,rn);

			i = pstmt.executeUpdate();

			if(i>0)
			{
				System.out.println("Data updated successfully...");
			}
			else
			{
				System.out.println("Data not updated...");
			}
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
			pstmt = con.prepareStatement("select * from tybbaca");

			rs = pstmt.executeQuery();

			if(rs.next())
			{
				System.out.println("ROLLNO \t NAME \t MARKS");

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
class jdbcPre5
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
		x.update();
		x.display();
	}
}