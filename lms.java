import library.Library;
import java.util.Scanner;

class lms{
    public static void main(String args[]){
        System.out.println("****WELCOME TO THE LIBRARY****");

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        while(true){
            System.out.println("Choose an option: ");
            System.out.println("1->Enter");
            System.out.println("2->Issue book");
            System.out.println("3->Renew book");
            System.out.println("4->Return book");
            System.out.println("5->Manage subscription");
            System.out.println("6->View account");
            System.out.println("7->Pay fine");
            System.out.println("8->View books");
            System.out.println("9->Generate usage report");
            System.out.println("10->Checkout");

            int userInput = scanner.nextInt();

            switch (userInput){
                case 1 -> {
                    System.out.println("Enter your details: \n");
                    scanner.nextLine();

                    String name = scanner.nextLine();
                    int rollno = scanner.nextInt();
                    library.enter(name, rollno);
                }
                case 2 -> library.issueBook();
                case 3 -> library.renewBook();
                case 4 -> library.returnBook();
                case 5 -> library.manageSubscription();
                case 6 -> library.viewAccount();
                case 7 -> library.payFine();
                case 8 -> library.viewBooks();
                case 9 -> library.generateUsageReport();
                case 10 -> {
                    System.out.println("Enter your roll no.: \n");
                    scanner.nextLine();
                    int rollno = scanner.nextInt();
                    library.checkout(rollno);
                }

                default -> System.out.println("Enter a valid choice!");

            }
            if(userInput==10) break;
        }
    }
}
