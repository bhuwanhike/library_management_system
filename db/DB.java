package db;
import java.io.File;
import java.io.IOException;

public interface student{
    String name;
    int rollno;
    boolean entered;
    boolean checkout;
}

public class DB{
    public File connectToDB(){
        
        try {
            
            File obj = new File("students.txt");
           
            if (obj.createNewFile()) {
                System.out.println("Database created!");
                System.out.println("Connected to database successfully!");
            }
            else {
                System.out.println("Connected to database successfully!");

            }
        }
        catch (IOException e) {
            System.out.println("Can't connect to database at the moment.");
        }
        
    }

    public void checkDB(){
        
    }
}