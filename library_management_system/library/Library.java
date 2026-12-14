package library;

public class Library{
   public void enter(){
      boolean student = checkDB();
      if(student){
         student.entered = true;
         student.checkout = false;
      }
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