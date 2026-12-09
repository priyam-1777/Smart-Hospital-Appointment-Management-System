import java.io.*;
public class Ques1{
public static void main(String[] args) throws IOException {
    File f=new File("student.txt");
    //Q1
    if(!f.exists()){
        System.out.println("file is created");
        f.createNewFile();
    }
    
    //Q2
    System.out.println(f.getName());
    System.out.println(f.getPath());
    System.out.println(f.getAbsolutePath());

    //Q3

    FileWriter fw=new FileWriter("student.txt");
    fw.write("Welcome to file writer");
    fw.append("\nStored in another folder");
    fw.close();

    // Q4
    File f1=new File("notes.txt");
     if(!f1.exists()){
        System.out.println("file 1 is created");
        f.createNewFile();
    }
    FileWriter fw1=new FileWriter("notes.txt");
    fw1.write("welcome to notes text file");
    fw1.close();

    FileReader fr=new FileReader("notes.txt");
    File f3=new File("copy.txt");
    FileWriter fw3=new FileWriter("copy.txt");
    int n;
    while((n=fr.read())!=-1){
      System.out.print((char)n);
      fw3.append((char)n);

    }
    fw3.close();

}
}