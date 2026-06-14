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
            System.out.println("4 Check the status of book....");
            System.out.println("5 you want book ?");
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
                    rs=st.executeQuery("select * from book where bookid="+id);
                    if(rs.next())
                    {
                        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
                    }
                    else{
                        System.out.println("book is not available !");
                    }
                    break;
                case 4:
                    sc.nextLine();
                    System.out.println("Enter Book Name :");
                    String issid=sc.nextLine();
                    rs=st.executeQuery("select * from book where issued='true' and bookname='"+issid+"'");
                    if(rs.next())
                    {
                        System.out.println("book is issued");  
                    }
                    else{
                        System.out.println("book is not issued");
                    }
                    break;
                case 5:
                    sc.nextLine();
                    System.out.println("which book you want enter name of book:");
                    String ch=sc.nextLine();
                    System.out.println("your Name :");
                    String name=sc.nextLine();
                    System.out.println("your phone number :");
                    String no=sc.nextLine();
                    rs=st.executeQuery("select * from book where issued='false' and bookname='"+ch+"'");
                    if(rs.next())
                    {
                        int jk=st.executeUpdate("update book set issued='true',cname='"+name+"',number='"+no+"' where bookname='"+ch+"'");
                        System.out.println("Book issued successfully");
                    }
                    else{
                        System.out.println("book is issued");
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