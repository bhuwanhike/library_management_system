package library;
import db.DB;


public class Library{
    DB db = new DB();
   public void enter(String name, int rollno){
       db.registerStudent(name, rollno);
      // boolean student = checkDB();
      // var student = DB.registerStudent(name, rollno);
      // if(student){
      //    student.entered = true;
      //    student.checkout = false;
      // }
      System.out.println("Entry Approved!");
   }
   public void issueBook(){}
   public void renewBook(){}
   public void returnBook(){}
   public void manageSubscription(){}
   public void viewAccount(){}
   public void payFine(){}
   public void searchForBook(){}
   public void generateUsageReport(){}
   public void checkout(){}
}
