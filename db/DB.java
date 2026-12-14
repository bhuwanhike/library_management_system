package db;
import java.io.File;
import java.io.IOException;
import com.google.gson.Gson;
import java.io.FileWriter;
import java.util.UUID;
import java.io.BufferedReader;

 class Student{
     private int rollno;
     private String name;
     private boolean entered;
     private boolean checkout;
     private String id;

     public Student(String id, String name, int rollno, boolean entered, boolean checkout){
         this.id = id;
         this.rollno = rollno;
         this.name = name;
         this.entered = entered;
         this.checkout = checkout;
     }


    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getRollno(){
        return rollno;
    }
    public void setRollno(int rollno){
        this.rollno = rollno;
    }
    public boolean getEntered(){
        return entered;
    }
    public void setEntered(boolean entered){
        this.entered = entered;
    }
    public boolean getCheckout(){
        return checkout;
    }
    public void setCheckout(boolean checkout){
        this.checkout = checkout;
    }
}

public class DB{
    Gson gson = new Gson();

    public File connectToDB(){

        File obj = new File("db/students.txt");

        try {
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

 return obj;

    }
    public Student checkDB(int rollno){
        File file = connectToDB();

        try(BufferedReader reader = new BufferedReader(new FileReader("db/students.txt")) ){
            String line;
            while((line = read.readLine()) != null){
                if(line.trim().isEmpty()) continue;

                Student student = gson.fromJson(line, Student.class);

                if(rollno==student.getRollno()){
                    return student;
                }
            }
        }
        catch(IOException e){
            System.out.println("File not found!");
            e.printStackTrace();
        }

        return null;


    }

    public void registerStudent(String name, int rollno){
        Student userExists = checkDB(rollno);
        if(!userExists){
            String id = UUID.randomUUID().toString().replace("-", "").substring(0,8);
            Student student = new Student(id, name, rollno, true, false);
            String studentJson = gson.toJson(student);

            try (FileWriter writer
                        = new FileWriter("db/students.txt", true)) {

                       writer.write(
                           studentJson+"\n");

                       System.out.println("Successfully written.");
                   }
                   catch (IOException e) {
                       System.out.println("An error has occurred while writing to file.");
                       e.printStackTrace();
                   }

        }
        else{

        }


    }


}
