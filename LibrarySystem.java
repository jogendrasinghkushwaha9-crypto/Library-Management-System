import java.util.Scanner;
import java.sql.*;
public class LibrarySystem{
    public static void main(String[] args) throws Exception {
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "");
        Statement st=con.createStatement();
        ResultSet rs;
        int eff;
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("Library System !");
            System.out.println("1 Insert new book....");
            System.out.println("2 Display Details of Book....");
            System.out.println("3 Search the book is available....");
            System.out.println("4 Check the issued book....");
            System.out.println("5 check the unissued book....");
            System.out.println("6 Exit....\n");
            System.out.println("What you want : ");
            int n=sc.nextInt();
            switch (n) {
                case 1:
                    sc.nextLine();
                    System.out.println("Enter name of books");
                    String bn=sc.nextLine();
                    eff=st.executeUpdate("insert into book(bookname) values('"+bn+"')");          
                    break;
                case 2:
                    rs=st.executeQuery("select * from book");
                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
                    }                    
                    break;
                case 3:
                    System.out.println("Enter Book Id :");
                    int id=sc.nextInt();
                    rs=st.executeQuery("select * from book where id="+id);
                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
                    }
                    break;
                case 4:
                    rs=st.executeQuery("select * from book where issued='true'");
                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
                    }     
                    break;
                case 5:
                    rs=st.executeQuery("select * from book where issued='false'");
                    while(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
                    }  
                    break;
                case 6:
                    System.exit(0);
                    break;
            
                default:
                    break;
            }
        }
    }
}