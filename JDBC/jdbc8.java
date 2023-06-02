import java.io.*;
import java.lang.*;
import java.sql.*;

class XYZ
{
 	Connection con;
 	Statement stmt;
 	ResultSet rs;
 	String sql,nm;
 	int rn,i,ch;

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
	public void choice()
	{
		try
		{
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

			System.out.println("1.Delete the record by rollno.");
			System.out.println("2.Delete the record by name.");
			System.out.print("Select your choice : ");
			ch = Integer.parseInt(br.readLine());

			switch(ch)
			{
				case 1:
						System.out.print("Enter a rollno to delete the record: ");
						rn = Integer.parseInt(br.readLine());

						sql = "delete * from tybbaca where rollno="+rn;
						stmt = con.createStatement();
						i = stmt.executeUpdate(sql);

						if(i>0)
						{
							System.out.println("\n\n Data deleted successfully.\n\n");
						}
						else
						{
							System.out.println("\n\n Data not Deleted.\n\n");
						}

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
							System.out.println("Data not found.");
						}
						break;
				case 2:
						System.out.print("Enter a name to delete the record: ");
						nm = br.readLine();

						sql = "delete * from tybbaca where name='"+nm+"'";
						stmt = con.createStatement();
						i = stmt.executeUpdate(sql);

						if(i>0)
						{
							System.out.println("\n\n Data deleted successfully.\n\n");
						}
						else
						{
							System.out.println("\n\n Data not Deleted.\n\n");
						}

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
							System.out.println("Data not found.");
						}
						break;
				default:
						System.out.println("Invalid choice...");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class jdbc8
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
		x.choice();
	}
}
