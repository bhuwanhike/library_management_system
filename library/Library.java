package library;
import db.DB;
import java.util.Scanner;


public class Library{
    DB db = new DB();
   public void enter(String name, int rollno){
       db.registerStudent(name, rollno);
       System.out.println("Entry Approved!");
   }
   public void issueBook(){}
   public void renewBook(){}
   public void returnBook(){}
   public void manageSubscription(){}
   public void viewAccount(){}
   public void payFine(){}
   public void viewBooks(){

       db.showBooks();
   }
   public void generateUsageReport(){}
   public void checkout(int rollno){
       db.exitLibrary(rollno);

   }
}
