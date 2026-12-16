package db;
import java.io.File;
import java.io.IOException;
import com.google.gson.Gson;
import java.io.FileWriter;
import java.io.FileReader;
import java.util.UUID;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;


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

    public String getId(){
        return id;
    }
    public void setId(){
        this.id = id;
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

 class Book{
     private String bookId;
     private String bookTitle;
     private String bookAuthor;
     private String description;

     public Book(String bookId, String bookTitle, String bookAuthor, String description){
         this.bookId = bookId;
         this.bookTitle = bookTitle;
         this.bookAuthor = bookAuthor;
         this.description = description;
     }

     public String getBookId(){
         return bookId;
     }
     public String getBookTitle(){
         return bookTitle;
     }
     public String getBookAuthor(){
         return bookAuthor;
     }
     public String getDescription(){
         return description;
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
            while((line = reader.readLine()) != null){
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
        String id = UUID.randomUUID().toString().replace("-", "").substring(0,8);

        if(userExists==null){
            Student studentData = new Student(id, name, rollno, true, false);

            String studentJson = gson.toJson(studentData);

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
            Student studentData = new Student(userExists.getId(), name, rollno, true, false);
            updateStudent(rollno, userExists);
        }

    }

    public void updateStudent(int rollno, Student updatedData) {
        Path originalPath = Path.of("db/students.txt");
        Path tempPath = Path.of("db/students_tmp.txt");

        try (BufferedReader reader = Files.newBufferedReader(originalPath);
             BufferedWriter writer = Files.newBufferedWriter(tempPath)) {

            String line;
            while ((line = reader.readLine()) != null) {
                Student student = gson.fromJson(line, Student.class);

                if (student.getRollno() == rollno) {
                    writer.write(gson.toJson(updatedData));
                } else {
                    writer.write(line);
                }
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            Files.move(tempPath, originalPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void exitLibrary(int rollno){
        Student userExists = checkDB(rollno);
        if(userExists.getCheckout()){
            System.out.println("Student already checked out!");
        }
        else{
            Student updatedData = new Student(userExists.getId(), userExists.getName(), rollno, false, true);

            updateStudent(rollno, updatedData);
            System.out.println("Checkout success!");
        }

    }

    public void showBooks(){

        try(BufferedReader reader = new BufferedReader(new FileReader("db/books.txt")) ){
            System.out.println("Available books:");
            String line;
            int i = 1;
            while((line = reader.readLine()) != null){
                if(line.trim().isEmpty()) continue;

                Book book = gson.fromJson(line, Book.class);

                System.out.print(i+". ");
                System.out.println("Book id: " + book.getBookId());
                System.out.println("Title: " + book.getBookTitle());
                System.out.println("Author: " + book.getBookAuthor());
                System.out.println("Description: " + book.getDescription());
                System.out.println();

                i++;

            }
        }
        catch(IOException e){
            System.out.println("Books file not found!");
            e.printStackTrace();
        }




    }





}
